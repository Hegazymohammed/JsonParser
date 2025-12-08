package org.example.validator;

import org.example.constants.ValidationResult;

import static org.example.constants.ValidationResult.VALID;

public class PrimitiveValidator {

    private static final String TRUE = "true";
    private static final String FALSE = "false";

    public static boolean isBoolean(String value) {
        return TRUE.equals(value) || FALSE.equals(value);
    }

    public static boolean isNumeric(String value) {
        if (value == null || value.isBlank()) return false;

        int i = 0;
        boolean hasDecimal = false;

        if (value.charAt(0) == '-') {
            if (value.length() == 1) return false;
            i = 1;
        }

        for (; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch == '.') {
                if (hasDecimal) return false;
                hasDecimal = true;
                continue;
            }
            if (!Character.isDigit(ch)) return false;
        }
        return true;
    }

    public static boolean isValidPrimitive(String value) {
        if (value == null) return false;
        value = value.trim();

        return isValidNull(value)
                || isBoolean(value)
                || isNumeric(value);
    }
    public  static boolean isValidNull(String value){
        if(value==null) return false;
        value=value.trim();
        return value.equals("null");
    }

    public static boolean isEmptyArray(String value){
         value=value.trim();
        return value.equals("[]");
    }



}
