package org.example;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

import static org.example.JsonValidator.*;
import static org.example.Main.*;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testStep2Parsing() {


            assertEquals(1, isValidSimpleJsonObject( ("src/main/resources/tests/step2/valid.json")));
            assertEquals(0, isValidSimpleJsonObject( ("src/main/resources/tests/step2/invalid2.json")));
            assertEquals(1, isValidSimpleJsonObject( ("src/main/resources/tests/step2/valid2.json")));
            assertEquals(0, isValidSimpleJsonObject( ("src/main/resources/tests/step2/invalid.json")));

        }
    @Test
     void tsetFirstStep(){


               assertEquals(1, isValidEmptyJsonObject( "src/main/resources/tests/step1/valid.json"));
                assertEquals(0, isValidEmptyJsonObject( ("src/main/resources/tests/step1/invalid.json")));

    }
    @Test
   void testStep3(){


            assertEquals(1, isValidBaseObject("src/main/resources/tests/step3/valid.json"));
             assertEquals(0, isValidBaseObject("src/main/resources/tests/step3/invalid.json"));

    }





}