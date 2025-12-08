package org.example.validator;


import org.example.constants.ArrayDataType;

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
        ArrayDataType expected = getArrayType(elements[0]);
        for (String element : elements) {
            element = element.trim();
            ArrayDataType currentType = getArrayType(element);
            if (!currentType.equals(expected)) return INVALID;
            if (element.startsWith("{") && element.endsWith("}")) {
                 boolean validateEmpty = validateEmptyObject(element) == VALID;
                if (validateEmpty) continue;
                boolean validateSimple = validateSimpleObject(element) == VALID;
                if (validateSimple) continue;
                return INVALID;
            } else if (element.startsWith("\"") && element.endsWith("\"")) continue;
              else if (PrimitiveValidator.isValidPrimitive(element)) continue;
                  else return INVALID;

            }
            return VALID;

    }

    public static ArrayDataType getArrayType(String token){
                        if(token.startsWith("\"") && token.endsWith("\""))
                            return ArrayDataType.STRING;
                        else if(PrimitiveValidator.isBoolean(token))
                            return ArrayDataType.BOOLEAN;
                        else if(PrimitiveValidator.isValidPrimitive(token))
                            return ArrayDataType.DIGIT;
                        else if(token.startsWith("{") && token.endsWith("}"))
                            return ArrayDataType.JSON;
      throw  new IllegalArgumentException("Unknown array element type");
    }


}
