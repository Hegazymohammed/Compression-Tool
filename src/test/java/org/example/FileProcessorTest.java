package org.example;

import org.example.io.*;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FileProcessorTest {

    @Test
    void processLine() {

        Map<Character, Integer> frequencyCounter = new HashMap<>();
        String line="Hello World!";
         Processor<Map<Character, Integer>> fileProcessor=new CharacterFrequencyProcessor();
        fileProcessor.process(line, frequencyCounter);

                assertAll(()->{
                    assertEquals(1, frequencyCounter.get('H'));
                    assertEquals(1, frequencyCounter.get('e'));
                    assertEquals(3, frequencyCounter.get('l'));
                    assertEquals(2, frequencyCounter.get('o'));
                    assertEquals(1, frequencyCounter.get(' '));
                });

    }

    @Test
    void testProcessFile(){
        Reader reader=new FileReader();


        Processor<Map<Character, Integer>> processor=new CharacterFrequencyProcessor();
        FileProcessor<Map<Character, Integer>> fileProcessor=new FileProcessor<>(   reader,processor);
        Map<Character, Integer> frequencyCounter = new HashMap<>();
        Map<Character, Integer> result=fileProcessor.process("src/main/resources/test.txt", frequencyCounter);
        assertAll(()->{
            assertEquals(333, result.get('X'));
            assertEquals(223000, result.get('t'));

        });


    }


}