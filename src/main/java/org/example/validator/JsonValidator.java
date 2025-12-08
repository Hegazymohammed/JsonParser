package org.example.validator;

import org.example.io.FileReaderService;
import org.example.io.PathValidator;

import java.nio.file.Path;

import static org.example.constants.ValidationResult.*;

public class JsonValidator {

    /**
     *   Validates that a file contains ONLY an empty JSON object: {}
     */
    public static int validateEmptyJsonFile(String filePath) {
        Path path = PathValidator.createPath(filePath);
        String content = FileReaderService.readFileContent(path);
        return JsonSyntaxValidator.validateEmptyObject(content);
    }

    /**
     *   Validates that a file contains a flat JSON object with primitives
     * Example: {"key": "value", "x": 10, "y": true}
     */
    public static int validateFlatJsonFile(String filePath) {
        Path path = PathValidator.createPath(filePath);
        String content = FileReaderService.readFileContent(path);
        return JsonSyntaxValidator.validateSimpleObject(content);
    }

    /**
     *   Validates that a file contains any supported JSON object
     */
    public static int validateJsonFile(String filePath) {
        Path path = PathValidator.createPath(filePath);
        String content = FileReaderService.readFileContent(path);

        if (JsonSyntaxValidator.validateEmptyObject(content) == INVALID)
            return INVALID;

        if (JsonSyntaxValidator.validateSimpleObject(content) == INVALID)
            return INVALID;

        return VALID;
    }

    public static int parseJson(String jsonObject ) {
           int JsonSyntax=JsonSyntaxValidator.validateEmptyObject(jsonObject);
              if(JsonSyntax==INVALID)return INVALID;
              int JsonSyntax2=JsonSyntaxValidator.validateSimpleObject(jsonObject);
                    if(JsonSyntax2==INVALID)return INVALID;
           return VALID;
    }
}
