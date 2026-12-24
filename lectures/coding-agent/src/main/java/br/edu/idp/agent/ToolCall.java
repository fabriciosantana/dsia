package br.edu.idp.agent;

import com.google.gson.*;
import java.util.*;
import java.util.regex.Pattern;

record ToolCall(String name, JsonObject arguments) {
    private static final Pattern LINE = Pattern.compile("tool:\\s*(\\w+)\\s*\\((\\{.*})\\)");
    private static final Gson JSON = new GsonBuilder().setStrictness(Strictness.STRICT).create();

    static List<ToolCall> parse(String response) {
        var calls = new ArrayList<ToolCall>();
        for (String line : response.lines().toList()) {
            var match = LINE.matcher(line.strip());
            if (!match.matches()) continue;
            try {
                calls.add(new ToolCall(match.group(1), JSON.fromJson(match.group(2), JsonObject.class)));
            } catch (JsonParseException ignored) {
                // Uma linha malformada não invalida as demais.
            }
        }
        return calls;
    }

    String required(String key) {
        var value = arguments.get(key);
        if (!(value instanceof JsonPrimitive p) || !p.isString()) {
            throw new IllegalArgumentException("Argumento textual obrigatório ausente ou inválido " + key);
        }
        return value.getAsString();
    }
}
