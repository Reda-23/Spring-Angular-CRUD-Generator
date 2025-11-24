package org.generator.service.strategy;

import lombok.*;
import org.generator.model.ModelDefinition;
import org.generator.model.FileGenerator;
import org.generator.utils.HandleBarsProcessorUtil;
import org.springframework.stereotype.Component;


import java.io.IOException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;


@Component
public class ReadmeGeneratorStrategy implements FileGeneratorStrategy {

    private final HandleBarsProcessorUtil util;

    public ReadmeGeneratorStrategy(HandleBarsProcessorUtil util) {
        this.util = util;
    }


    @Override
    public boolean shouldGenerate(ModelDefinition modelDefinition) {
        return true;
    }

    @Override
    public FileGenerator generate(ModelDefinition modelDefinition) throws IOException {

        ReadmeContext context = createReadmeContext(modelDefinition);
        String content = this.util.processTemplate("Readme", context);
        String fileName = "README.md";

        return new FileGenerator(fileName, content);
    }


    private ReadmeContext createReadmeContext(ModelDefinition definition) {
        ReadmeContext context = new ReadmeContext();
        context.modelName = definition.getModelName();
        context.currentTime = ZonedDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm z"));
        return context;
    }






    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ReadmeContext {

        private String modelName;
        private String currentTime;
    }
}
