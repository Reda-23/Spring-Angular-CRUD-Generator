package org.generator.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ModelDefinitionRequest {

    @NotBlank
    private String modelName;
    @Valid
    List<FieldDefinitionRequest> fieldDefinitionRequests;
    private boolean generateJpaEntity;
    private boolean generateRepository;
    private boolean generateService;
    private boolean generateController;
    private boolean generateAngularModel;
    private boolean generateAngularService;

}


