package org.generator.service.strategy;


import org.generator.model.ModelDefinition;
import org.generator.service.FileGenerator;

import java.io.IOException;

public interface FileGeneratorStrategy {


    boolean shouldGenerate(ModelDefinition modelDefinition);

    FileGenerator generate(ModelDefinition modelDefinition) throws IOException;
}
