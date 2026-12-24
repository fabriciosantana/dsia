package br.edu.idp.agent;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class CodingAgentTest {
    @TempDir Path root;

    @Test
    void executesToolsAndKeepsHistory() throws Exception {
        var answers = new ArrayDeque<>(List.of("""
                tool: edit_file({"path":"a","old_str":"","new_str":"áá"})
                tool: edit_file({"path":"a","old_str":"á","new_str":"$1"})
                tool: read_file({"filename":"a"})
                tool: list_files({"path":"."})
                """, "feito", "ok"));
        var requests = new ArrayList<List<LanguageModel.Message>>();
        var agent = new CodingAgent(history -> {
            requests.add(history);
            return answers.remove();
        }, new FileTools(root, path -> true).tools());
        var output = new ArrayList<String>();
        agent.runTurn("editar", output::add);
        agent.runTurn("continuar", output::add);
        assertEquals("$1á", Files.readString(root.resolve("a")));
        var history = requests.get(2);
        assertEquals("developer", history.get(0).role());
        assertTrue(history.get(5).content().contains("tool_result("));
        assertTrue(history.get(5).content().contains("$1á"));
        assertTrue(history.get(6).content().contains("\"filename\":\"a\""));
        assertEquals("feito", history.get(7).content());
        assertEquals("ok", output.get(2));
    }

    @Test
    void rejectsInvalidCallsAndProtectedPaths() throws Exception {
        var tools = new FileTools(root, path -> false).tools();
        var read = tools.stream().filter(t -> t.name().equals("read_file")).findFirst().orElseThrow();
        for (String path : List.of("../outside", ".env", ".git/config")) {
            var call = ToolCall.parse("tool: read_file({\"filename\":\"" + path + "\"})").get(0);
            var error = assertThrows(java.io.IOException.class, () -> read.action().execute(call));
            assertFalse(error instanceof NoSuchFileException);
        }
        assertTrue(ToolCall.parse("tool: edit_file({bad})").isEmpty());
    }

    @Test
    void respectsDenialAndMissingMatch() throws Exception {
        Files.writeString(root.resolve("a"), "original");
        var edit = new FileTools(root, path -> false).tools().stream()
                .filter(t -> t.name().equals("edit_file")).findFirst().orElseThrow();
        var calls = ToolCall.parse("""
                tool: edit_file({"path":"a","old_str":"","new_str":"novo"})
                tool: edit_file({"path":"a","old_str":"x","new_str":"novo"})
                """);
        assertEquals("denied", edit.action().execute(calls.get(0)).get("action"));
        assertEquals("old_str not found", edit.action().execute(calls.get(1)).get("action"));
        assertEquals("original", Files.readString(root.resolve("a")));
    }

    @Test
    void combinesTextAndSkipsReasoning() throws Exception {
        assertEquals("olá", OpenAiClient.outputText("""
                {"status":"completed","output":[{"type":"reasoning"},
                 {"type":"message","content":[{"type":"output_text","text":"ol"},
                 {"type":"output_text","text":"á"}]}]}
                """));
    }

    @Test
    void stopsRepeatedUnknownCalls() throws Exception {
        var output = new ArrayList<String>();
        var agent = new CodingAgent(history -> "tool: unknown({})", List.of());
        agent.runTurn("teste", output::add);
        assertEquals(21, output.size());
        assertTrue(output.get(20).contains("Limite"));
    }
}
