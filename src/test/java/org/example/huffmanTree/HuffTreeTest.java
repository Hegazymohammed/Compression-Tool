package org.example.huffmanTree;

import org.example.io.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

import static org.junit.jupiter.api.Assertions.*;

class HuffTreeTest {
    private HuffTree huffTree;

    @Test
    void buildTree() {
        Reader reader=new FileReader();
        Processor<Map<Character, Integer>> processor=new CharacterFrequencyProcessor();
        FileProcessor<Map<Character, Integer>> fileProcessor=new FileProcessor<>(   reader,processor);
        Map<Character, Integer> frequencyCounter = new HashMap<>();
        Map<Character, Integer> result=fileProcessor.process("src/main/resources/test.txt", frequencyCounter);

        PriorityQueue<HuffTree> queue=new PriorityQueue<>( );
        result.forEach((key, value1) -> queue.add(new HuffTree(key,value1)));
        HuffTree huffTree=HuffTree.buildTree(queue);
         assertNotNull(huffTree);

    }
    @BeforeEach
    void setUp() {
        PriorityQueue<HuffTree> queue = new PriorityQueue<>();

        queue.add(new HuffTree('C', 32));
        queue.add(new HuffTree('D', 42));
        queue.add(new HuffTree('E', 120));
        queue.add(new HuffTree('K', 7));
        queue.add(new HuffTree('L', 42));
        queue.add(new HuffTree('M', 24));
        queue.add(new HuffTree('U', 37));
        queue.add(new HuffTree('Z', 2));

        huffTree = HuffTree.buildTree(queue);
        assertNotNull(huffTree);
    }

    @Test
    void shouldEncodeCharacterE() {
        assertEquals("0", encode('E'));
    }

    @Test
    void shouldEncodeCharacterM() {
        assertEquals("11111", encode('M'));
    }

    @Test
    void shouldEncodeCharacterZ() {
        assertEquals("111100", encode('Z'));
    }

    private String encode(char character) {
        StringBuilder builder = new StringBuilder();
        HuffTree.encode(huffTree.root(), builder, character);
        return builder.toString();
    }

}