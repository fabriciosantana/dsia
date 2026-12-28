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
        for (String path : List.of("../outside", ".env", "link/outside", "secret.pem")) {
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
}
