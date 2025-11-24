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
public class ServiceGeneratorStrategy implements FileGeneratorStrategy{


    private final HandleBarsProcessorUtil util;


    public ServiceGeneratorStrategy(HandleBarsProcessorUtil util) {
        this.util = util;
    }



    @Override
    public boolean shouldGenerate(ModelDefinition modelDefinition) {
        return modelDefinition.isGenerateService();
    }

    @Override
    public FileGenerator generate(ModelDefinition modelDefinition) throws IOException {
        String fileName = EntityGeneratorStrategy.makeFirstLetterUppercase(modelDefinition.getModelName())+"Service.java";
        String content = this.util.processTemplate("Service",createServiceContext(modelDefinition));
        return new FileGenerator(fileName,content);
    }



    private ServiceContext createServiceContext (ModelDefinition modelDefinition){
        ServiceContext serviceContext = new ServiceContext();
        serviceContext.setModelName(modelDefinition.getModelName());
        serviceContext.setModelNameLowercase(modelDefinition.getModelName().toLowerCase());
        modelDefinition.getFieldDefinitions().stream().filter(FieldDefinition::getIsPrimaryKey)
                .findFirst()
                .ifPresent(f -> serviceContext.setPrimaryKeyJavaClassName(f.getDataType()));

        return serviceContext;
    }




    @Getter
    @Setter
    public static class ServiceContext{
        String modelName;
        String modelNameLowercase;
        String primaryKeyJavaClassName;
    }



}
