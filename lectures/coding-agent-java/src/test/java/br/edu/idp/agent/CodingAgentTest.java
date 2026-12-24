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
        }, new FileTools(root).tools());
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
    void readsAndWritesOutsideWorkingDirectory() throws Exception {
        Path work = Files.createDirectory(root.resolve("work"));
        Path target = Files.writeString(root.resolve(".env"), "fictício");
        var tools = new FileTools(work).tools();
        var edit = tools.stream().filter(t -> t.name().equals("edit_file")).findFirst().orElseThrow();
        var read = tools.stream().filter(t -> t.name().equals("read_file")).findFirst().orElseThrow();
        var calls = ToolCall.parse("""
                tool: edit_file({"path":"../.env","new_str":"novo"})
                tool: edit_file({"path":"../.env","old_str":"x"})
                tool: edit_file({"path":"../.env","old_str":"vo"})
                """);
        assertEquals("created_file", edit.action().execute(calls.get(0)).get("action"));
        assertEquals("old_str not found", edit.action().execute(calls.get(1)).get("action"));
        assertEquals("edited", edit.action().execute(calls.get(2)).get("action"));
        var args = new com.google.gson.JsonObject();
        args.addProperty("filename", target.toString());
        assertEquals("no", read.action().execute(new ToolCall("read_file", args)).get("content"));
    }

    @Test
    void followsSymbolicLinks() throws Exception {
        Path work = Files.createDirectory(root.resolve("work"));
        Path target = Files.writeString(root.resolve("target"), "original");
        Files.createSymbolicLink(work.resolve("link"), target);
        var replies = new ArrayDeque<>(List.of("""
                tool: edit_file({"path":"link","new_str":"alterado"})
                """, "ok"));
        var agent = new CodingAgent(history -> replies.remove(), new FileTools(work).tools());
        agent.runTurn("editar", ignored -> {});
        assertEquals("alterado", Files.readString(target));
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
    void continuesPastTwentyRounds() throws Exception {
        var output = new ArrayList<String>();
        var agent = new CodingAgent(history -> output.size() < 21 ? "tool: list_files({})" : "fim",
                new FileTools(root).tools());
        agent.runTurn("teste", output::add);
        assertEquals(22, output.size());
        assertEquals("fim", output.getLast());
    }

    @Test
    void stopsOnToolErrors() {
        assertTrue(ToolCall.parse("tool: edit_file({bad})").isEmpty());
        for (String reply : List.of("tool: unknown({})", "tool: read_file({})")) {
            var agent = new CodingAgent(history -> reply, new FileTools(root).tools());
            assertThrows(java.io.IOException.class, () -> agent.runTurn("teste", ignored -> {}));
        }
    }

    @Test
    void executesListingDespiteTrailingComment() throws Exception {
        Files.createFile(root.resolve("exemplo.txt"));
        var output = new ArrayList<String>();
        var agent = new CodingAgent(history -> {
            if (history.size() == 2) {
                return "tool: list_files({\"path\":\".\"})Não tenho acesso direto às ferramentas de sistema neste momento para listar o diretório atual.";
            }
            assertEquals("tool: list_files({\"path\":\".\"})", history.get(2).content());
            assertTrue(history.getLast().content().startsWith("tool_result("));
            assertTrue(history.getLast().content().contains("exemplo.txt"));
            return "exemplo.txt";
        }, new FileTools(root).tools());
        agent.runTurn("liste os arquivos do diretório atual", output::add);
        assertEquals(List.of("tool: list_files({\"path\":\".\"})", "exemplo.txt"), output);
    }

    @Test
    void distinguishesJsonStringsFromTrailingText() {
        var calls = ToolCall.parse("""
                tool: read_file({"filename":"a})b"}) texto ({})
                exemplo: tool: list_files({})
                tool: edit_file({"path":"a"}
                """);
        assertEquals(1, calls.size());
        assertEquals("a})b", calls.getFirst().argument("filename", ""));
    }
}
