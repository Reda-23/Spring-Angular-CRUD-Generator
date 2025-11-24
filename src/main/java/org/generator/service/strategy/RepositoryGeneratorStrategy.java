package org.generator.service.strategy;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.generator.model.FieldDefinition;
import org.generator.model.ModelDefinition;
import org.generator.model.FileGenerator;
import org.generator.utils.HandleBarsProcessorUtil;
import org.springframework.stereotype.Component;

import java.io.IOException;


@Component
public class RepositoryGeneratorStrategy implements FileGeneratorStrategy{

    private final HandleBarsProcessorUtil processorUtil;

    public RepositoryGeneratorStrategy(HandleBarsProcessorUtil processorUtil) {
        this.processorUtil = processorUtil;
    }


    @Override
    public boolean shouldGenerate(ModelDefinition modelDefinition) {
        return modelDefinition.isGenerateRepository();
    }

    @Override
    public FileGenerator generate(ModelDefinition modelDefinition) throws IOException {
        String content = this.processorUtil.processTemplate("Repository",createRepositoryContext(modelDefinition));
        String fileName = EntityGeneratorStrategy.makeFirstLetterUppercase(modelDefinition.getModelName())+"Repository.java";
        return new FileGenerator(fileName,content);
    }




    private RepositoryContext createRepositoryContext(ModelDefinition modelDefinition){
        RepositoryContext repositoryContext = new RepositoryContext();
        repositoryContext.setModelName(modelDefinition.getModelName());
        modelDefinition.getFieldDefinitions().stream().filter(FieldDefinition::getIsPrimaryKey).findFirst()
                .ifPresent(f ->{
                    repositoryContext.setFieldDataType(f.getDataType());
                });
        return repositoryContext;
    }

    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    public static class RepositoryContext{

        private String modelName;
        private String fieldDataType;
    }


}
