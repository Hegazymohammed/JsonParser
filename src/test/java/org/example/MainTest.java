package org.example;

import org.example.validator.JsonValidator;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.nio.file.Paths;


import static org.example.Main.*;
import static org.example.constants.ValidationResult.INVALID;
import static org.example.constants.ValidationResult.VALID;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPaseEmptyObject() {
        assertEquals(VALID,JsonValidator.validateEmptyJsonFile("src/main/resources/tests/step1/valid.json"));
        assertEquals(INVALID,JsonValidator.validateEmptyJsonFile("src/main/resources/tests/step1/invalid.json"));
                 }
    @Test
     void testValidateFlatJsonObject(){
        assertAll( ()->{
            assertEquals(VALID,JsonValidator.validateFlatJsonFile("src/main/resources/tests/step2/valid.json"));
            assertEquals(VALID,JsonValidator.validateFlatJsonFile("src/main/resources/tests/step2/valid2.json"));
            assertEquals(INVALID,JsonValidator.validateFlatJsonFile("src/main/resources/tests/step2/invalid.json"));
            assertEquals(INVALID,JsonValidator.validateFlatJsonFile("src/main/resources/tests/step2/invalid2.json"));
        });
     }
    @Test
   void testValidateSimpleJsonObject(){

         assertEquals(VALID,JsonValidator.validateJsonFile("src/main/resources/tests/step3/valid.json"));
       assertEquals(INVALID,JsonValidator.validateJsonFile("src/main/resources/tests/step3/invalid.json"));
        // test the behaviour if the json object contains json objects  inside
        assertEquals(VALID,JsonValidator.validateJsonFile("src/main/resources/tests/step4/valid.json"));


    }

    @Test
    void testValidateSimpleObjectWithNestedJson(){
        assertEquals(VALID,JsonValidator.validateJsonFile("src/main/resources/tests/step4/valid2.json"));
    }




}