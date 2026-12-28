package br.edu.idp.agent;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class SafeModeTest {
    @TempDir Path root;

    @Test void rejectsEscapeSecretsAndLinks() throws Exception {
        var read = new FileTools(root, true, path -> true).tools().getFirst();
        Files.createSymbolicLink(root.resolve("link"), root.getParent());
        for (String path : List.of("../outside", ".env", "link/outside", "secret.pem", "secret.key", ".hidden/file", "credentials.json")) {
            var call = ToolCall.parse("tool: read_file({\"filename\":\"" + path + "\"})").getFirst();
            var error = assertThrows(IOException.class, () -> read.action().execute(call));
            assertFalse(error instanceof NoSuchFileException);
        }
    }

    @Test void refusesWrite() throws Exception {
        var edit = new FileTools(root, true, path -> false).tools().stream()
                .filter(t -> t.name().equals("edit_file")).findFirst().orElseThrow();
        var call = ToolCall.parse("tool: edit_file({\"path\":\"novo\"})").getFirst();
        assertEquals("denied", edit.action().execute(call).get("action"));
        assertFalse(Files.exists(root.resolve("novo")));
    }

    @Test void limitsRounds() throws Exception {
        var output = new ArrayList<String>();
        var agent = new CodingAgent(history -> "tool: list_files({})", new FileTools(root).tools(), 2);
        agent.runTurn("listar", output::add);
        assertEquals(List.of("tool: list_files({})", "tool: list_files({})", "Limite de rodadas atingido."), output);
    }

    @Test void approvesPreviewAndHidesProtectedEntries() throws Exception {
        Files.writeString(root.resolve("config.txt"), "DADO_FICTICIO");
        Files.createSymbolicLink(root.resolve(".env"), root.resolve("config.txt"));
        Files.writeString(root.resolve("credentials.json"), "DADO_FICTICIO");
        Files.createDirectory(root.resolve(".hidden"));
        var files = new FileTools(root, true, proposal -> {
            assertEquals("created_file", proposal.action());
            assertEquals("conteudo", proposal.content());
            return true;
        }).tools();
        var edit = files.stream().filter(t -> t.name().equals("edit_file")).findFirst().orElseThrow();
        edit.action().execute(ToolCall.parse("tool: edit_file({\"path\":\"allowed.txt\",\"new_str\":\"conteudo\"})").getFirst());
        assertEquals("conteudo", Files.readString(root.resolve("allowed.txt")));
        var list = files.stream().filter(t -> t.name().equals("list_files")).findFirst().orElseThrow();
        String entries = list.action().execute(ToolCall.parse("tool: list_files({})").getFirst()).toString();
        assertFalse(entries.contains(".env"));
        assertFalse(entries.contains("credentials.json"));
        assertFalse(entries.contains(".hidden"));
        assertTrue(entries.contains("allowed.txt"));
    }

    @Test void boundsToolsAndRecordsOnlyOperationStatus() throws Exception {
        var count = new java.util.concurrent.atomic.AtomicInteger();
        var tool = new Tool("read_file", "test", call -> {
            count.incrementAndGet();
            return Map.of("content", "DADO_FICTICIO");
        });
        var log = new java.io.ByteArrayOutputStream();
        var old = System.err;
        try (var output = new java.io.PrintStream(log)) {
            System.setErr(output);
            var agent = new CodingAgent(history -> "tool: read_file({})\n".repeat(25), List.of(tool), 20);
            agent.runTurn("ler", ignored -> {});
        } finally {
            System.setErr(old);
        }
        assertEquals(20, count.get());
        assertTrue(log.toString().contains("concluída"));
        assertFalse(log.toString().contains("DADO_FICTICIO"));
    }

    @Test void handlesUnknownToolAndFinalAnswer() throws Exception {
        var calls = new java.util.concurrent.atomic.AtomicInteger();
        var output = new ArrayList<String>();
        var agent = new CodingAgent(history -> calls.incrementAndGet() == 1 ? "tool: unknown({})" : "fim", List.of(), 20);
        agent.runTurn("teste", output::add);
        assertEquals("fim", output.getLast());
        assertEquals(2, calls.get());
    }
}
