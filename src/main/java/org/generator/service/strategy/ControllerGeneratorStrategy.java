package org.generator.service.strategy;

import lombok.Getter;
import lombok.Setter;
import org.generator.model.FieldDefinition;
import org.generator.model.ModelDefinition;
import org.generator.model.FileGenerator;
import org.generator.utils.HandleBarsProcessorUtil;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class ControllerGeneratorStrategy implements FileGeneratorStrategy{

    private final HandleBarsProcessorUtil processorUtil;


    public ControllerGeneratorStrategy(HandleBarsProcessorUtil processorUtil) {
        this.processorUtil = processorUtil;
    }


    @Override
    public boolean shouldGenerate(ModelDefinition modelDefinition) {
        return modelDefinition.isGenerateController();
    }

    @Override
    public FileGenerator generate(ModelDefinition modelDefinition) throws IOException {
        String content = this.processorUtil.processTemplate("Controller", createControllerContext(modelDefinition));
        String fileName = EntityGeneratorStrategy.makeFirstLetterUppercase(modelDefinition.getModelName())+"Controller.java";
        return new FileGenerator(fileName,content);
    }



    private ControllerContext createControllerContext(ModelDefinition modelDefinition){
        ControllerContext controllerContext = new ControllerContext();
        controllerContext.setModelName(modelDefinition.getModelName());
        controllerContext.setModelNameLowercase(modelDefinition.getModelName().toLowerCase());
        modelDefinition.getFieldDefinitions().stream().filter(FieldDefinition::getIsPrimaryKey)
                .findFirst()
                .ifPresent(field -> {
                    controllerContext.setPrimaryKeyJavaClassName(field.getDataType());
                });
        return controllerContext;
    }




    @Getter
    @Setter
    public static class ControllerContext{
        String modelName;
        String modelNameLowercase;
        String primaryKeyJavaClassName;
    }
}
