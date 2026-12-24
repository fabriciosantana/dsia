package br.edu.idp.agent;

import io.github.cdimascio.dotenv.Dotenv;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Scanner;

public final class Main {
    public static void main(String[] args) throws InterruptedException {
        var env = Dotenv.configure().ignoreIfMissing().load();
        String key = env.get("OPENAI_API_KEY");
        if (key == null || key.isBlank()) {
            System.err.println("Defina OPENAI_API_KEY no ambiente ou no arquivo .env.");
            System.exit(1);
        }
        var model = new OpenAiClient(key, env.get("OPENAI_MODEL", "gpt-5.6-terra"));
        try (var input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            var files = new FileTools(Path.of("."), path -> {
                System.out.print("Confirmar gravação em " + path + "? [s/N] ");
                return input.hasNextLine() && input.nextLine().strip().equalsIgnoreCase("s");
            });
            var agent = new CodingAgent(model, files.tools());
            System.out.println("Arquivos lidos serão enviados à OpenAI.");
            while (true) {
                System.out.print("\033[94mVocê\033[0m: ");
                if (!input.hasNextLine()) break;
                agent.runTurn(input.nextLine(), reply ->
                        System.out.println("\033[93mAssistente\033[0m: " + reply));
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
