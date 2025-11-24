package org.generator.service.strategy;

import lombok.Getter;
import lombok.Setter;
import org.generator.model.FileGenerator;
import org.generator.model.ModelDefinition;
import org.generator.utils.HandleBarsProcessorUtil;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;


@Component
public class AngularModelStrategy implements FileGeneratorStrategy{

    private final HandleBarsProcessorUtil processorUtil;

    public AngularModelStrategy(HandleBarsProcessorUtil processorUtil) {
        this.processorUtil = processorUtil;
    }

    @Override
    public boolean shouldGenerate(ModelDefinition modelDefinition) {
        return modelDefinition.isGenerateAngularModel();
    }

    @Override
    public FileGenerator generate(ModelDefinition modelDefinition) throws IOException, ClassNotFoundException {
        String baseName = toKebabCase(modelDefinition.getModelName()+"Model");
        String content = this.processorUtil.processTemplate("AngularModel",angularContext(modelDefinition));
        String fileName = baseName + ".ts";
        return new FileGenerator(fileName,content);
    }


    private AngularModel angularContext(ModelDefinition modelDefinition){
        AngularModel angularModel = new AngularModel();
        angularModel.setModelName(modelDefinition.getModelName());
        List<AngularField> angularFields = modelDefinition.getFieldDefinitions().stream().map(f -> {
                AngularField angularField = new AngularField();
                angularField.setFieldName(f.getFieldName());
                angularField.setTsType(fromJavaToTypeScript(f.getDataType()));
                return angularField;
        }).toList();
        angularModel.setFields(angularFields);

    return angularModel;
    }


    private static String fromJavaToTypeScript(String fieldType){
        String tsType = "string";
        List<String> number = List.of("int", "Long", "double", "BigDecimal");
        List<String> date = List.of("LocalDate", "LocalDateTime");

        if (fieldType.equalsIgnoreCase("boolean")){
           tsType = "boolean";
        } else if (number.contains(fieldType)) {
            tsType = "number";
        }else if (date.contains(fieldType)){
            tsType = "Date";
        }
        return tsType;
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
    public static class AngularModel{
        private String modelName;
        private List<AngularField> fields;

    }

    @Getter
    @Setter
    public static class AngularField{
        private String fieldName;
        private String tsType;
    }


}
