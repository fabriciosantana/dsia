package br.edu.idp.agent;

import java.io.IOException;
import java.util.Map;

record Tool(String name, String description, Action action) {
    @FunctionalInterface
    interface Action {
        Map<String, ?> execute(ToolCall call) throws IOException;
    }
}
