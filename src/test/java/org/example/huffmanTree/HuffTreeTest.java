package org.example.huffmanTree;

import org.example.io.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

import static org.junit.jupiter.api.Assertions.*;

class HuffTreeTest {
    private HuffTree huffTree;
    private Map<Character,Integer>getFrequencesFromFile(){
        Reader reader=new FileReader();
        Processor<Map<Character, Integer>> processor=new CharacterFrequencyProcessor();
        FileProcessor<Map<Character, Integer>> fileProcessor=new FileProcessor<>(   reader,processor);
        Map<Character, Integer> frequencyCounter = new HashMap<>();
        return fileProcessor.process("src/main/resources/test.txt", frequencyCounter);
    }
    @Test
    void buildTree() {

        Map<Character, Integer> result=getFrequencesFromFile();

        PriorityQueue<HuffTree> queue=new PriorityQueue<>( );
        result.forEach((key, value1) -> queue.add(new HuffTree(key,value1)));
        HuffTree huffTree=HuffTree.buildTree(queue);
       Map<Character,BitSet>encodingCharacter=new HashMap<>();
       result.forEach((key,value)->{
           String code = huffTree.encode(key);
           BitSet bits = new BitSet(code.length());

           for (int i = 0; i < code.length(); i++) {
               if (code.charAt(i) == '1') {
                   bits.set(i);
               }
           }

           encodingCharacter.put(key, bits);;

       });
       encodingCharacter.forEach((key,value)-> {
           System.out.print(key+"  ");
           for (int i = 0; i < value.length(); i++) {
               System.out.print(!value.get(i) ?0:1);
           }
           System.out.println();
       });

    }

    @Test
    void testMakePrefixForChar(){

        Map<Character, Integer> result=getFrequencesFromFile();

        PriorityQueue<HuffTree> queue=new PriorityQueue<>( );
        result.forEach((key, value1) -> queue.add(new HuffTree(key,value1)));
        HuffTree huffTree=HuffTree.buildTree(queue);
        assert huffTree != null;
        Map<Character,String>encodingCharacter=huffTree.geAllEncode();
       // encodingCharacter. forEach((key,value)-> System.out.println(key+"  "+value));
        assertEquals("1100101111110110001100",encodingCharacter.get('#'));
        assertEquals("11001000000001",encodingCharacter.get('0'));


    }
    @Test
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
        assertEquals("11111", encode('M'));
        assertEquals("111100", encode('Z'));
        assertEquals("0", encode('E'));
    }




    private String encode(char character) {
        StringBuilder builder = new StringBuilder();
        HuffTree.encode(huffTree.root(), builder, character);

        return builder.toString();
    }

}