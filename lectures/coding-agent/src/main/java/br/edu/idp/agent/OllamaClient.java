package br.edu.idp.agent;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.List;
import java.util.Map;

final class OllamaClient implements LanguageModel {
    private static final String TOOL_PROTOCOL = """
            Você opera um terminal. Para listar arquivos, responda exclusivamente com a linha abaixo, sem Markdown:
            tool: list_files({"path":"."})
            Pare imediatamente após a chamada. Aguarde tool_result para informar os nomes reais.
            """;
    private static final Gson JSON = new Gson();
    private final HttpClient http = HttpClient.newHttpClient();
    private final String model;
    private final URI endpoint;

    OllamaClient(String model) {
        this(model, URI.create("http://localhost:11434/api/chat"));
    }

    OllamaClient(String model, URI endpoint) {
        this.model = model;
        this.endpoint = endpoint;
    }

    private record ChatResponse(Message message, String error) {}

    @Override
    public String respond(List<Message> history) throws IOException, InterruptedException {
        var messages = history.stream()
                .map(m -> m.role().equals("developer") ? new Message("system", m.content() + TOOL_PROTOCOL) : m)
                .toList();
        String body = JSON.toJson(Map.of("model", model, "messages", messages,
                "stream", false, "think", false, "options", Map.of("num_predict", 5000, "temperature", 0)));
        var request = HttpRequest.newBuilder(endpoint)
                .timeout(Duration.ofMinutes(3))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        try {
            var response = http.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new IOException("Ollama HTTP " + response.statusCode() + " (" + model + ") " + response.body());
            }
            var chat = JSON.fromJson(response.body(), ChatResponse.class);
            if (chat != null && chat.error() != null) throw new IOException(chat.error());
            if (chat == null || chat.message() == null || chat.message().content() == null
                    || chat.message().content().isBlank()) {
                throw new IOException("Resposta sem texto do Ollama.");
            }
            return chat.message().content();
        } catch (ConnectException e) {
            throw new IOException("Não foi possível conectar ao Ollama em " + endpoint, e);
        } catch (JsonParseException e) {
            throw new IOException("Resposta JSON inválida do Ollama.", e);
        }
    }
}
