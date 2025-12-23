package org.example;

import org.example.huffmanTree.HuffCode;
import org.example.huffmanTree.HuffTree;
import org.example.io.*;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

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


    void EncodeThewords(){
        String path="src/main/resources/test.txt";
        String newPath="src/main/resources/";
        Reader reader=new FileReader();
        Processor<Map<Character, Integer>> processor=new CharacterFrequencyProcessor();
        FileProcessor<Map<Character, Integer>> fileProcessor=new FileProcessor<>(   reader,processor);
        Map<Character, Integer> frequencyCounter = new HashMap<>();
        Map<Character, Integer> result=fileProcessor.process(path, frequencyCounter);

        HuffTree huffTree=HuffTree.buildTree(result);
        Map<Character, HuffCode>prefix=huffTree.getTableOfPrefix();


    }

      @Test
    void encodeTheWords() throws IOException {

        String inputPath = "src/main/resources/test.txt";
        String outputPath = "src/main/resources/test1.txt";

        /* 1️⃣ Count character frequencies */
        Map<Character, Integer> frequencyCounter = new HashMap<>();

        try (InputStream in = new
                FileInputStream(inputPath)) {
            int b;
            while ((b = in.read()) != -1) {
                char c = (char) b;
                frequencyCounter.merge(c, 1, Integer::sum);
            }
        }

        /* 2️⃣ Build Huffman Tree */
        HuffTree huffTree = HuffTree.buildTree(frequencyCounter);

        /* 3️⃣ Generate prefix table */
        Map<Character, HuffCode> prefixTable = huffTree.getTableOfPrefix();


        try (
                InputStream in = new FileInputStream(inputPath);
                BitFileWriter writer =
                        new BitFileWriter(new FileOutputStream(outputPath))
        ) {

            writer.writeByte(prefixTable.size());

            for (var entry : prefixTable.entrySet()) {
                writer.writeByte(entry.getKey());
                writer.writeByte(entry.getValue().length());

                BitSet bits = entry.getValue().bits();
                for (int i = 0; i < entry.getValue().length(); i++) {
                    writer.writeBit(bits.get(i) ? 1 : 0);
                }
            }


            int b;
            while ((b = in.read()) != -1) {
                char c = (char) b;
                HuffCode code = prefixTable.get(c);

                for (int i = 0; i < code.length(); i++) {
                    writer.writeBit(code.bits().get(i) ? 1 : 0);
                }
            }
        }
    }



}