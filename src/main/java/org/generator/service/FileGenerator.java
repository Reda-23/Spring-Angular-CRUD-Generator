package org.generator.service;

import lombok.Getter;

@Getter
public class FileGenerator {

    private final String fileName;
    private final String content;


    public FileGenerator(String fileName, String content) {
        this.fileName = fileName;
        this.content = content;
    }
}
