package org.generator.service.strategy;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import lombok.Setter;
import org.generator.model.ModelDefinition;
import org.generator.model.FileGenerator;
import org.generator.utils.HandleBarsProcessorUtil;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class EntityGeneratorStrategy implements FileGeneratorStrategy{


    private final HandleBarsProcessorUtil util;

    public EntityGeneratorStrategy(HandleBarsProcessorUtil util) {
        this.util = util;
    }




    @Override
    public boolean shouldGenerate(ModelDefinition modelDefinition) {
        return modelDefinition.isGenerateJpaEntity();
    }

    @Override
    public FileGenerator generate(ModelDefinition modelDefinition) throws IOException {
        String content = this.util.processTemplate("Entity",createEntityContext(modelDefinition));

        String fileName = makeFirstLetterUppercase(modelDefinition.getModelName()) + "Entity.java";
        return new FileGenerator(fileName,content);
    }



    public EntityContext createEntityContext(ModelDefinition definitionRequest){
        EntityContext entityContext = new EntityContext();

        entityContext.setModelName(definitionRequest.getModelName());
        List<EntityField> entityFields = definitionRequest.getFieldDefinitions()
                .stream().map(f -> new EntityField(f.getFieldName(), f.getDataType(), f.getIsPrimaryKey(), f.getIsRequired()))
                .map(fi ->{
                    if (fi.isPrimaryKey) fi.isRequired = false;
                    return fi;
                })
                .collect(Collectors.toList());
        entityContext.setFields(entityFields);
        Set<String> imports1 = Set.of("jakarta.persistence.Entity","jakarta.persistence.Id",
                "jakarta.persistence.GeneratedValue","jakarta.persistence.GenerationType","jakarta.validation.constraints.NotNull",
                "lombok.Getter","lombok.Setter","lombok.NoArgsConstructor","lombok.AllArgsConstructor");
        Set<String> imports2 = definitionRequest.getFieldDefinitions()
                .stream().map(f -> getImportPath(f.getDataType()))
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        Set<String> imports = Stream.concat(imports1.stream(), imports2.stream()).collect(Collectors.toSet());
        entityContext.setImports(imports);
        return entityContext;

    }


    private String getImportPath (String dataType){
        Map<String, String> dynamicImports = Map.of("LocalDate", "java.time.LocalDate", "UUID", "java.util.UUID", "LocalDateTime", "java.time.LocalDateTime");
        return dynamicImports.get(dataType);
    }




    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    public static class EntityContext{
        private String modelName;
        private List<EntityField> fields;
        private Set<String> imports;
    }

    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    public static class EntityField{
        private String fieldName;
        private String dataType;
        private boolean isPrimaryKey;
        private boolean isRequired;

    }


    static String makeFirstLetterUppercase(String filename){
        String letter = String.valueOf(filename.charAt(0));
        String s = filename.substring(1);
        return letter.toUpperCase()+s;

    }


}
