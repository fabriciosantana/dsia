package br.edu.idp.agent;

import com.google.gson.*;
import java.util.*;
import java.util.regex.Pattern;

record ToolCall(String name, JsonObject arguments) {
    private static final Pattern PREFIX = Pattern.compile("tool:\\s*(\\w+)\\s*\\(\\s*(?=\\{)");
    private static final Gson JSON = new GsonBuilder().setStrictness(Strictness.STRICT).create();

    static List<ToolCall> parse(String response) {
        var calls = new ArrayList<ToolCall>();
        for (String line : response.lines().toList()) {
            var match = PREFIX.matcher(line.stripLeading());
            if (!match.lookingAt()) continue;
            String rest = line.stripLeading().substring(match.end());
            int end = closingParenthesis(rest);
            if (end < 0) continue;
            try {
                calls.add(new ToolCall(match.group(1), JSON.fromJson(rest.substring(0, end), JsonObject.class)));
            } catch (JsonParseException ignored) {
                // Uma linha malformada não invalida as demais.
            }
        }
        return calls;
    }

    // Parênteses dentro de strings JSON fazem parte dos argumentos.
    private static int closingParenthesis(String text) {
        boolean quoted = false;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (quoted && c == '\\') i++;
            else if (c == '"') quoted = !quoted;
            else if (!quoted && c == ')') return i;
        }
        return -1;
    }

    String protocolLine() {
        return "tool: " + name + "(" + arguments + ")";
    }

    String argument(String key, String fallback) {
        if (!arguments.has(key)) return fallback;
        var value = arguments.get(key);
        if (!(value instanceof JsonPrimitive p) || !p.isString()) {
            throw new IllegalArgumentException("Argumento textual inválido para " + key);
        }
        return value.getAsString();
    }
}
