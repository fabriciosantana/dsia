package br.edu.idp.agent;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.function.Predicate;

final class FileTools {
    private final Path root;
    private final Predicate<Path> approveWrite;

    FileTools(Path root, Predicate<Path> approveWrite) throws IOException {
        this.root = root.toRealPath();
        this.approveWrite = approveWrite;
    }

    List<Tool> tools() {
        return List.of(
                new Tool("read_file", "(filename: string) Read a UTF-8 file.", this::read),
                new Tool("list_files", "(path: string) List directory entries. Use . for root.", this::list),
                new Tool("edit_file", "(path: string, old_str: string, new_str: string) Replace the first literal match. Empty old_str creates or overwrites the file.", this::edit));
    }

    private Path resolve(String name) throws IOException {
        Path path = root.resolve(name).normalize();
        if (!path.startsWith(root)) throw new IOException("Caminho fora do projeto.");
        Path current = root;
        for (Path part : root.relativize(path)) {
            current = current.resolve(part);
            if (Files.isSymbolicLink(current) || part.toString().startsWith(".env")
                    || part.toString().equals(".git")) {
                throw new IOException("Caminho protegido.");
            }
        }
        return path;
    }

    private Map<String, ?> read(ToolCall call) throws IOException {
        Path path = resolve(call.required("filename"));
        if (!Files.isRegularFile(path)) throw new IOException("Arquivo inválido.");
        return Map.of("file_path", path.toString(), "content", Files.readString(path));
    }

    private Map<String, ?> list(ToolCall call) throws IOException {
        Path path = resolve(call.arguments().has("path") ? call.required("path") : ".");
        try (var files = Files.list(path)) {
            var entries = files.sorted().map(file -> Map.of(
                    "filename", file.getFileName().toString(),
                    "type", Files.isDirectory(file, LinkOption.NOFOLLOW_LINKS) ? "dir" : "file")).toList();
            return Map.of("path", path.toString(), "files", entries);
        }
    }

    private Map<String, ?> edit(ToolCall call) throws IOException {
        Path path = resolve(call.required("path"));
        String old = call.required("old_str");
        String replacement = call.required("new_str");
        if (Files.exists(path) && !Files.isRegularFile(path)) throw new IOException("Arquivo inválido.");
        if (!old.isEmpty()) {
            String original = Files.readString(path);
            int index = original.indexOf(old);
            if (index < 0) return Map.of("path", path.toString(), "action", "old_str not found");
            replacement = original.substring(0, index) + replacement + original.substring(index + old.length());
        }
        if (!approveWrite.test(path)) return Map.of("action", "denied");
        Files.writeString(path, replacement);
        return Map.of("path", path.toString(), "action", old.isEmpty() ? "created_file" : "edited");
    }
}
