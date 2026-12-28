package br.edu.idp.agent;

import java.io.IOException;
import java.util.List;

@FunctionalInterface
interface LanguageModel {
    record Message(String role, String content) {}

    String respond(List<Message> history) throws IOException, InterruptedException;
}
