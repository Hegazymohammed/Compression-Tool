package org.example.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class FileReader implements Reader{
    @Override
    public Stream<String> read(String filePath) {
        Path path = PathService.getPath(filePath);

        try{
            return Files.lines(path);
        } catch (IOException e) {
            System.out.println("Error reading file: this files doesn't exist" + e.getMessage());
        }
        return null;
    }


}
