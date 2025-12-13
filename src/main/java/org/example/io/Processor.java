package org.example.io;

public interface Processor <T> {
    void process(String line, T result);
}