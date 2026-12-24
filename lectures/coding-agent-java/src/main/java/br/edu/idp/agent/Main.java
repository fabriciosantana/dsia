package br.edu.idp.agent;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Scanner;

public final class Main {
    public static void main(String[] args) throws InterruptedException {
        try (var input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            var provider = ModelProvider.select(args);
            var model = provider.create(System.getenv());
            var files = new FileTools(Path.of("."));
            var agent = new CodingAgent(model, files.tools());
            System.out.println("Gravação automática sem restrição de diretório. Arquivos lidos serão enviados ao provedor " + provider + ".");
            while (true) {
                System.out.print("\033[94mVocê\033[0m: ");
                if (!input.hasNextLine()) break;
                agent.runTurn(input.nextLine(), reply ->
                        System.out.println("\033[93mAssistente\033[0m: " + reply));
            }
        } catch (IOException | IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
