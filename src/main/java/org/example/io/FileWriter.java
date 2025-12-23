package org.example.io;

import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class FileWriter  {

    public final FileOutputStream fileOutputStream;
    public final FileReader fileReader;
    public FileWriter(FileOutputStream fileOutputStream, FileReader fileReader) {
        this.fileOutputStream = fileOutputStream;
        this.fileReader = fileReader;
    }


    public void write(String stringPath) {
        Stream<String> fileStreamLines=fileReader.read(stringPath);
        Processor<Map<Character, Integer>> processor=new CharacterFrequencyProcessor();
        FileProcessor<Map<Character, Integer>> fileProcessor=new FileProcessor<>(   fileReader,processor);
        Map<Character, Integer> frequencyCounter = new HashMap<>();
        Map<Character, Integer> result=fileProcessor.process(stringPath, frequencyCounter);

    }

}
