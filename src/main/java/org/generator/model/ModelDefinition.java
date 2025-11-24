package org.generator.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ModelDefinition {

    private String modelName;
    private List<FieldDefinition> fieldDefinitions;
    private boolean generateJpaEntity;
    private boolean generateRepository;
    private boolean generateService;
    private boolean generateController;
    private boolean generateAngularModel;
    private boolean generateAngularService;
}
