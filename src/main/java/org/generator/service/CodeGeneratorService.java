package org.generator.service;

import org.generator.model.FileGenerator;
import org.generator.model.ModelDefinition;
import org.generator.service.strategy.FileGeneratorStrategy;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class CodeGeneratorService {

    private List<FileGeneratorStrategy> fileGeneratorStrategies;

    public CodeGeneratorService(List<FileGeneratorStrategy> fileGeneratorStrategies){
        this.fileGeneratorStrategies = fileGeneratorStrategies;
    }


    public List<FileGenerator> generateCode(ModelDefinition modelDefinition){

        List<FileGenerator> generatedFiles = fileGeneratorStrategies.stream()
                .filter(file -> file.shouldGenerate(modelDefinition))
                .map(gFile -> {
                    try {
                        return gFile.generate(modelDefinition);
                    } catch (IOException | ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                })
                .toList();
        return generatedFiles;
    }




}
