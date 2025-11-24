package org.generator.dto.mapper;


import org.generator.dto.ModelDefinitionRequest;
import org.generator.model.FieldDefinition;
import org.generator.model.ModelDefinition;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ModelMapper {



    public ModelDefinition toModelDefinition(ModelDefinitionRequest modelDefinitionRequest){
        ModelDefinition modelDefinition = new ModelDefinition();
        List<FieldDefinition> fieldDefinitions = modelDefinitionRequest.getFieldDefinitionRequests()
                .stream().map(field -> new FieldDefinition(field.getFieldName(), field.getDataType(), field.getIsPrimaryKey(), field.getIsRequired()))
                .toList();
        modelDefinition.setModelName(modelDefinitionRequest.getModelName());
        modelDefinition.setFieldDefinitions(fieldDefinitions);
        modelDefinition.setGenerateController(modelDefinitionRequest.isGenerateController());
        modelDefinition.setGenerateService(modelDefinitionRequest.isGenerateService());
        modelDefinition.setGenerateJpaEntity(modelDefinitionRequest.isGenerateJpaEntity());
        modelDefinition.setGenerateRepository(modelDefinitionRequest.isGenerateRepository());
        modelDefinition.setGenerateAngularModel(modelDefinitionRequest.isGenerateAngularModel());
        modelDefinition.setGenerateAngularService(modelDefinitionRequest.isGenerateAngularService());

        return modelDefinition;
    }

}
