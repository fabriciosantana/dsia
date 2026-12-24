package br.edu.idp.agent;

import com.google.gson.*;
import java.io.IOException;
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.List;
import java.util.Map;

final class OpenAiClient implements LanguageModel {
    private final HttpClient http = HttpClient.newHttpClient();
    private final String apiKey;
    private final String model;

    OpenAiClient(String apiKey, String model) {
        this.apiKey = apiKey;
        this.model = model;
    }

    @Override
    public String respond(List<Message> history) throws IOException, InterruptedException {
        String body = new Gson().toJson(Map.of(
                "model", model, "input", history, "max_output_tokens", 5000));
        var request = HttpRequest.newBuilder(URI.create("https://api.openai.com/v1/responses"))
                .timeout(Duration.ofMinutes(3))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        var response = http.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new IOException("OpenAI retornou HTTP " + response.statusCode());
        }
        return outputText(response.body());
    }

    static String outputText(String body) throws IOException {
        var response = JsonParser.parseString(body).getAsJsonObject();
        if (!"completed".equals(response.get("status").getAsString())) {
            throw new IOException("Resposta incompleta da OpenAI.");
        }
        var text = new StringBuilder();
        for (var item : response.getAsJsonArray("output")) {
            var message = item.getAsJsonObject();
            if (!"message".equals(message.get("type").getAsString())) continue;
            for (var element : message.getAsJsonArray("content")) {
                var part = element.getAsJsonObject();
                switch (part.get("type").getAsString()) {
                    case "output_text" -> text.append(part.get("text").getAsString());
                    case "refusal" -> text.append(part.get("refusal").getAsString());
                }
            }
        }
        if (text.isEmpty()) throw new IOException("Resposta sem texto.");
        return text.toString();
    }
}
