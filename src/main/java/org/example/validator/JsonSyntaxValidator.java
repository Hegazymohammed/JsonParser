package org.example.validator;


import java.util.function.Predicate;

import static org.example.constants.ValidationResult.*;
import static org.example.validator.PrimitiveValidator.isEmptyArray;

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
           else  if (PrimitiveValidator.isValidPrimitive(value)) continue;
           else if(value.startsWith("{") && value.endsWith("}")){
                 Boolean validateEmpty=validateEmptyObject(value)==VALID;
                 if(validateEmpty)continue;
                 Boolean validateSimple=validateSimpleObject(value)==VALID;
                 if(validateSimple)continue;

            }

            return INVALID;
        }
        return VALID;
    }

    public static  int parseArray(String value) {
        if (isEmptyArray(value)) return VALID;
        //parse Integer
        value = value.replace("[", "").replace("]", "");
        String[] elements = value.split(",");
        String symetrics = elements[0].charAt(0) + "";
        for (String element : elements) {
            element = element.trim();
            if (!element.startsWith(symetrics)) return INVALID;
            if (element.startsWith("{") && element.endsWith("}")) {
                symetrics = elements[0].charAt(0) + "";
                boolean validateEmpty = validateEmptyObject(element) == VALID;
                if (validateEmpty) continue;
                boolean validateSimple = validateSimpleObject(element) == VALID;
                if (validateSimple) continue;
                return INVALID;
            } else if (element.startsWith("\"") && element.endsWith("\"")) {
                saveStartOfPrv(element);
                continue;
            }
                else if (PrimitiveValidator.isValidPrimitive(element)) continue;
                else return INVALID;

            }
            return 0;

    }

    public static String saveStartOfPrv(String s){
        return s.trim().charAt(0)+"";
    }


}
