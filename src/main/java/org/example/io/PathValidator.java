package org.example.io;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class PathValidator {

    public static Path createPath(String absolutePath) {
        Path path = Paths.get(absolutePath);

        if (!Files.exists(path) || !Files.isRegularFile(path)) {
            throw new IllegalArgumentException(
                    "File does not exist or is not a regular file: " + path
            );
        }
        return path;
    }
}