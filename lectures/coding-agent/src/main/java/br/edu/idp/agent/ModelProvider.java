package br.edu.idp.agent;

import java.util.Map;

enum ModelProvider {
    OPENAI, OLLAMA;

    static ModelProvider select(String[] args) {
        if (args.length == 0) return OPENAI;
        if (args.length == 1) {
            for (var provider : values()) {
                if (provider.name().equalsIgnoreCase(args[0])) return provider;
            }
        }
        throw new IllegalArgumentException("Uso: java -jar coding-agent.jar [openai|ollama]");
    }

    LanguageModel create(Map<String, String> env) {
        return switch (this) {
            case OPENAI -> {
                String key = env.get("OPENAI_API_KEY");
                if (key == null || key.isBlank()) {
                    throw new IllegalArgumentException("Defina OPENAI_API_KEY no ambiente.");
                }
                yield new OpenAiClient(key, env.getOrDefault("OPENAI_MODEL", "gpt-5.6-terra"));
            }
            case OLLAMA -> new OllamaClient(env.getOrDefault("OLLAMA_MODEL", "lfm3:1.7b-q4_K_M"));
        };
    }
}
