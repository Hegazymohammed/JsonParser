package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.function.Predicate;

public class JsonValidator {

    private static final int VALID = 1;
    private static final int INVALID = 0;
    private static final String FALSE = "false";
    private static final String TRUE = "true";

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
    public static int  ValidEmptyJsonObject(String  json) {
         Predicate<String>validEmptyJsonObject=(content  -> content.isEmpty() || !content.startsWith("{") || !content.endsWith("}"));
         if (validEmptyJsonObject.test(json))
            return INVALID;
         return VALID;
    }
    public static int isValidEmptyJsonObject(String path) {
        Path basePath = createPath(path );
        String token=readFileContent(basePath);
        return ValidEmptyJsonObject(Objects.requireNonNull(token));
    }

    public static int isValidBaseObject(String path) {
            Path basePath = createPath(path );
            String token=readFileContent(basePath);
           int condition1=ValidEmptyJsonObject(Objects.requireNonNull(token));
           if(condition1==INVALID)
               return INVALID;
           int condition2=ValidSimpleJsonObject(Objects.requireNonNull(token));
              if(condition2==INVALID)
                return INVALID;


           return VALID;
    }

    public static int isValidSimpleJsonObject(String json){
        Path basePath = createPath(json );
        String token=readFileContent(basePath);
        return ValidSimpleJsonObject(Objects.requireNonNull(token));
    }
    /**
     * Validates a simple JSON object with string key-value pairs:
     * Example: {"key": "value"}
     */
    public static int ValidSimpleJsonObject(String json) {
        if (json == null) return INVALID;


        String content = json.trim();
        if (content.startsWith("{") && content.endsWith("}")) {
            content = content.substring(1, content.length() - 1).trim();
        }

        if (content.isEmpty()) {
            return VALID;
        }


        if (content.endsWith(",")) {
            return INVALID;
        }

        String[] keyValuePairs = content.split(",");

        for (String rawPair : keyValuePairs) {
            String pair = rawPair.trim();
            if (pair.isEmpty()) return INVALID;


            String[] keyAndValue = pair.split(":", 2);
            if (keyAndValue.length != 2) return INVALID;

            String key = keyAndValue[0].trim();
            String value = keyAndValue[1].trim();


            if (!key.startsWith("\"") || !key.endsWith("\"")) {
                return INVALID;
            }


            if (value.startsWith("\"") && value.endsWith("\"")) {

                continue;
            }

            if (value.equals("null")) {
                continue;
            }

            if (isNumericOrBooleanObject(value)) {
                continue;
            }

            // not any valid primitive
            return INVALID;
        }

        return VALID;
    }




    private static boolean isBooleanObject(String value) {
         value=value.trim();
        return FALSE.equals(value) || TRUE.equals(value);
    }




    private static boolean isNumericObject(String value) {
        if (value == null || value.isBlank()) return false;

        int i = 0;
        boolean hasDecimal = false;


        if (value.charAt(0) == '-') {
            if (value.length() == 1) return false; // only "-"
            i = 1;
        }

        for (; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch == '.') {
                if (hasDecimal) return false;
                hasDecimal = true;
                continue;
            }
            if (!Character.isDigit(ch)) {
                return false;
            }
        }
        return true;
    }
    private static boolean isIntegerObject(String value) {
        Predicate<String> predicate=(content  -> content.isEmpty() || !content.contains("null"));
        if(predicate.test(value))
            return false;

        return true;
    }

    private static Boolean isNumericOrBooleanObject(String value) {
        if (value == null) return false;
        value = value.trim();
        return isNumericObject(value) || isBooleanObject(value);
    }
}
