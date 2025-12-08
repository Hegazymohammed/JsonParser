package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    private static final int VALID = 1;
    private static final int INVALID = 0;

    private static String readFileContent(Path path) {
        try {
            return Files.readString(path).trim();
        } catch (IOException e) {
            throw new RuntimeException("Error reading file: " + path, e);
        }
    }

    public static Path createPath(String absolutePath) {
        Path path = Paths.get(absolutePath);

        if (!Files.exists(path) || !Files.isRegularFile(path)) {
            throw new IllegalArgumentException(
                    "File does not exist or is not a regular file: " + path
            );
        }

        return path;
    }

    /**
     * Validates only an empty JSON object: {}
     */
    public static int isValidEmptyJsonObject(Path path) {
        if (!Files.exists(path) || !Files.isRegularFile(path)) {
            throw new IllegalArgumentException(
                    "File does not exist or is not a regular file: " + path
            );
        }
         String content = readFileContent(path);
         if (content.isEmpty() || !content.startsWith("{") || !content.endsWith("}")) {
            return INVALID;
        }

        return VALID;
    }

    /**
     * Validates a simple JSON object with string key-value pairs:
     * Example: {"key": "value"}
     */
    public static int isValidSimpleJsonObject(Path path) {
        int isValidBaseObject = isValidEmptyJsonObject(path);
        if (isValidBaseObject == INVALID) {
            return INVALID;
        }

        String content = readFileContent(path)
                .replace("{", "")
                .replace("}", "")
                .trim();

        if (content.endsWith(",")) {
            return INVALID;
        }

        String[] keyValuePairs = content.split(",");

        for (String pair : keyValuePairs) {

            if (pair.isEmpty() || !pair.contains(":")) {
                return INVALID;
            }

            String[] keyAndValue = pair.split(":", 2);

            if (keyAndValue.length != 2) {
                return INVALID;
            }

            String key = keyAndValue[0].trim();
            String value = keyAndValue[1].trim();

            if (!key.startsWith("\"") || !key.endsWith("\"")) {
                return INVALID;
            }

            if (value.isEmpty()) {
                return INVALID;
            }
        }

        return VALID;
    }

    public static void main(String[] args) {

    }
}
