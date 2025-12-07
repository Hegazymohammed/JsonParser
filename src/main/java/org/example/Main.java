package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Collectors;


public class Main {

    public static int simpleParser(String absoluatePath){
        Path path = Paths.get(absoluatePath);
        if(!Files.exists(path)||!Files.isRegularFile(path))
            throw new IllegalArgumentException("File does not exist or is not a regular file: " + path);
        try {
           String lines=Files.readAllLines(path).stream().collect(Collectors.joining()).trim();
            if(lines.isEmpty()||!lines.startsWith("{")||!lines.endsWith("}"))return 0;
            return 1;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    public static void main(String[] args) {


    }

    public void tsetFirstStep(){
        int valid =simpleParser("src/main/resources/tests/step1/valid.json");
        System.out.println(valid ==1);
        int invalid=simpleParser("src/main/resources/tests/step1/invalid.json");
        System.out.println(invalid==1);
    }
}