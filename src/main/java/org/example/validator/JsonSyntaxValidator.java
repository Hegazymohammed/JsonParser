package org.example.validator;


import static org.example.constants.ValidationResult.*;

public class JsonSyntaxValidator {

    public static int validateEmptyObject(String json) {
        if (json == null || json.isEmpty()) return INVALID;
        if (!json.startsWith("{") || !json.endsWith("}")) return INVALID;
        return VALID;
    }

    public static int validateSimpleObject(String json) {
        if (json == null) return INVALID;

        String content = json.trim();
        content = content.substring(1, content.length() - 1).trim();

        if (content.isEmpty()) return VALID;
        if (content.endsWith(",")) return INVALID;

        String[] keyValuePairs = content.split(",");

        for (String rawPair : keyValuePairs) {
            String pair = rawPair.trim();
            if (pair.isEmpty()) return INVALID;

            String[] keyAndValue = pair.split(":", 2);
            if (keyAndValue.length != 2) return INVALID;

            String key = keyAndValue[0].trim();
            String value = keyAndValue[1].trim();

            if (!key.startsWith("\"") || !key.endsWith("\"")) return INVALID;

            if (value.startsWith("\"") && value.endsWith("\"")) continue;
            if (PrimitiveValidator.isValidPrimitive(value)) continue;

            return INVALID;
        }
        return VALID;
    }
}
