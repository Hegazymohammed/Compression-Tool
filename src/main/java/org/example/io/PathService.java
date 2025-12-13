package org.example.io;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class PathService {
    public static Path getPath(String fileName) {
        Path path= Paths.get(fileName);
        if(!Files.exists(path)||!Files.isRegularFile(path))
            throw new IllegalArgumentException("File does not exist: "+path);
        return path;

    }
}
