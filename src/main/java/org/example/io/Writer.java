package org.example.io;

public interface Writer extends AutoCloseable{

    void write(String bits);
    void flush();

}
