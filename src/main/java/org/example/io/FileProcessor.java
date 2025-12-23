package org.example.io;

import java.util.stream.Stream;

public class FileProcessor<T> {

    private final  Reader fileReader;
    private final Processor<T> lineProcessor;

    public FileProcessor(Reader fileReader,  Processor<T> lineProcessor) {
        this.fileReader = fileReader;
        this.lineProcessor = lineProcessor;
    }

    public T process(String filePath, T result) {
        try (Stream<String> lines = fileReader.read(filePath)) {
            lines.forEach(line -> lineProcessor.process(line, result));
        }
        return result;
    }


}