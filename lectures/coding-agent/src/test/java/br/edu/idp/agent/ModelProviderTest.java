package br.edu.idp.agent;

import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class ModelProviderTest {
    @Test
    void selectsProviderAndRequiresKeyOnlyForOpenAi() {
        assertEquals(ModelProvider.OPENAI, ModelProvider.select(new String[0]));
        assertThrows(IllegalArgumentException.class, () -> ModelProvider.OPENAI.create(Map.of()));
        assertInstanceOf(OpenAiClient.class, ModelProvider.select(new String[]{"openai"})
                .create(Map.of("OPENAI_API_KEY", "teste")));
        assertInstanceOf(OllamaClient.class, ModelProvider.select(new String[]{"ollama"}).create(Map.of()));
        assertThrows(IllegalArgumentException.class, () -> ModelProvider.select(new String[]{"outro"}));
    }

    @Test
    void exchangesMessagesWithLocalChatEndpoint() throws Exception {
        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        var body = new AtomicReference<String>();
        server.createContext("/api/chat", exchange -> {
            try (exchange) {
                body.set(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
                var result = """
                        {"message":{"role":"assistant","content":"Olá"},"done":true}
                        """.getBytes(StandardCharsets.UTF_8);
                exchange.sendResponseHeaders(200, result.length);
                exchange.getResponseBody().write(result);
            }
        });
        server.start();
        try {
            var endpoint = URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/api/chat");
            var client = new OllamaClient("teste", endpoint);
            var history = List.of(new LanguageModel.Message("developer", "instruções"),
                    new LanguageModel.Message("user", "oi"));
            assertEquals("Olá", client.respond(history));
            var request = JsonParser.parseString(body.get()).getAsJsonObject();
            assertEquals("teste", request.get("model").getAsString());
            assertFalse(request.get("stream").getAsBoolean());
            var messages = request.getAsJsonArray("messages");
            assertEquals("system", messages.get(0).getAsJsonObject().get("role").getAsString());
            assertEquals("oi", messages.get(1).getAsJsonObject().get("content").getAsString());
        } finally {
            server.stop(0);
        }
    }
}
