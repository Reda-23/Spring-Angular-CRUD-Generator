package org.generator.service.strategy;

import lombok.Getter;
import lombok.Setter;
import org.generator.model.FieldDefinition;
import org.generator.model.FileGenerator;
import org.generator.model.ModelDefinition;
import org.generator.utils.HandleBarsProcessorUtil;
import org.springframework.stereotype.Component;


import java.io.IOException;


@Component
public class AngularServiceStrategy implements FileGeneratorStrategy {



    private final HandleBarsProcessorUtil util;

    public AngularServiceStrategy(HandleBarsProcessorUtil util) {
        this.util = util;
    }

    @Override
    public boolean shouldGenerate(ModelDefinition modelDefinition) {
        return modelDefinition.isGenerateAngularService();
    }

    @Override
    public FileGenerator generate(ModelDefinition modelDefinition) throws IOException, ClassNotFoundException {
        String baseName = toKebabCase(modelDefinition.getModelName()+"Service");
        String content = this.util.processTemplate("AngularService",angularServiceContext(modelDefinition));
        String fileName = baseName + ".ts";
        return new FileGenerator(fileName,content);
    }

    private AngularService angularServiceContext(ModelDefinition modelDefinition){
        AngularService angularService = new AngularService();
        angularService.setModelName(modelDefinition.getModelName());
        angularService.setModelNameLowercase(modelDefinition.getModelName().toLowerCase());
        angularService.setTsPkType(modelDefinition.getFieldDefinitions().stream()
                .filter(FieldDefinition::getIsPrimaryKey).findFirst()
                .map(FieldDefinition::getDataType).toString());

        return angularService;
    }

    public static String toKebabCase(String className) {
        if (className == null || className.isEmpty()) {
            return "";
        }
        String kebab = className.replaceAll("([a-z0-9])([A-Z])", "$1-$2").toLowerCase();
        return kebab;
    }



    @Getter
    @Setter
    public static class AngularService{
        private String modelName;
        private String modelNameLowercase;
        private String tsPkType;
    }
}
