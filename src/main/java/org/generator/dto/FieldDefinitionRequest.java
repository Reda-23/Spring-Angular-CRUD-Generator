package org.generator.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class FieldDefinitionRequest {

    @NotBlank
    private String fieldName;
    @NotBlank
    private String dataType;
    private Boolean isPrimaryKey;
    private Boolean isRequired;
}
