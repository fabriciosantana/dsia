package br.edu.idp.agent;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

final class FileTools {
    private final Path workingDirectory;

    private final boolean safe;
    private final java.util.function.Predicate<Path> approve;

    FileTools(Path workingDirectory) {
        this(workingDirectory, false, path -> true);
    }

    FileTools(Path workingDirectory, boolean safe, java.util.function.Predicate<Path> approve) {
        this.safe = safe;
        this.approve = approve;
        this.workingDirectory = workingDirectory.toAbsolutePath();
    }

    List<Tool> tools() {
        return List.of(
                new Tool("read_file", "(filename: string) Read a UTF-8 file.", this::read),
                new Tool("list_files", "(path: string) List directory entries. Use . for the working directory.", this::list),
                new Tool("edit_file", "(path: string, old_str: string, new_str: string) Replace the first literal match. Empty old_str creates or overwrites the file.", this::edit));
    }

    private Path resolve(String name) throws IOException {
        if (name.equals("~") || name.startsWith("~/")) {
            name = System.getProperty("user.home") + name.substring(1);
        }
        Path path = Path.of(name);
        if (safe) {
            Path root = workingDirectory.toRealPath();
            Path candidate = root.resolve(path).normalize();
            if (!candidate.startsWith(root)) throw new IOException("Caminho fora da pasta autorizada.");
            Path current = root;
            for (Path part : root.relativize(candidate)) {
                current = current.resolve(part);
                String component = part.toString().toLowerCase(Locale.ROOT);
                if (Files.isSymbolicLink(current) || component.startsWith(".")
                        || component.endsWith(".pem") || component.endsWith(".key"))
                    throw new IOException("Caminho protegido.");
            }
            return candidate;
        }
        if (path.isAbsolute()) return path;
        return workingDirectory.resolve(path).toFile().getCanonicalFile().toPath();
    }

    private Map<String, ?> read(ToolCall call) throws IOException {
        Path path = resolve(call.argument("filename", "."));
        return Map.of("file_path", path.toString(), "content", Files.readString(path));
    }

    private Map<String, ?> list(ToolCall call) throws IOException {
        Path path = resolve(call.argument("path", "."));
        try (var files = Files.list(path)) {
            var entries = files.map(file -> Map.of(
                    "filename", file.getFileName().toString(),
                    "type", Files.isRegularFile(file) ? "file" : "dir")).toList();
            return Map.of("path", path.toString(), "files", entries);
        }
    }

    private Map<String, ?> edit(ToolCall call) throws IOException {
        Path path = resolve(call.argument("path", "."));
        String old = call.argument("old_str", "");
        String replacement = call.argument("new_str", "");
        if (!old.isEmpty()) {
            String original = Files.readString(path);
            int index = original.indexOf(old);
            if (index < 0) return Map.of("path", path.toString(), "action", "old_str not found");
            replacement = original.substring(0, index) + replacement + original.substring(index + old.length());
        }
        if (safe && !approve.test(path)) return Map.of("action", "denied");
        Files.writeString(path, replacement);
        return Map.of("path", path.toString(), "action", old.isEmpty() ? "created_file" : "edited");
    }
}
