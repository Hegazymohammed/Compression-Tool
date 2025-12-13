package org.example.io;

import java.util.Map;

public class CharacterFrequencyProcessor implements Processor<Map<Character, Integer>> {
    @Override
    public void process(String line, Map<Character, Integer> frequencyCounter) {
        if (frequencyCounter == null) return;
        int length = line.length();
        for (int i = 0; i < length; i++) {
            Character ch = line.charAt(i);
            frequencyCounter.put(ch, frequencyCounter.getOrDefault(ch, 0) + 1);

        }
    }
}
