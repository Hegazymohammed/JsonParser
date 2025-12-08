package org.example;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

import static org.example.JsonValidator.isValidBaseObject;
import static org.example.Main.*;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testStep2Parsing() {
        assertAll(()->{

            assertEquals(1, isValidSimpleJsonObject(createPath("src/main/resources/tests/step2/valid.json")));
            assertEquals(0, isValidSimpleJsonObject(createPath("src/main/resources/tests/step2/invalid2.json")));
            assertEquals(1, isValidSimpleJsonObject(createPath("src/main/resources/tests/step2/valid2.json")));
            assertEquals(0, isValidSimpleJsonObject(createPath("src/main/resources/tests/step2/invalid.json")));
        });
        }
    @Test
     void tsetFirstStep(){
            assertAll(()->{

                assertEquals(1, isValidEmptyJsonObject(createPath("src/main/resources/tests/step1/valid.json")));
                assertEquals(0, isValidEmptyJsonObject(createPath("src/main/resources/tests/step1/invalid.json")));
            });
    }
    @Test
   void testStep3(){


            assertEquals(1, isValidBaseObject("src/main/resources/tests/step3/valid.json"));
          assertEquals(0, isValidBaseObject("src/main/resources/tests/step3/invalid.json"));

    }





}