package org.generator.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class FieldDefinition {

    private String fieldName;
    private String dataType;
    private Boolean isPrimaryKey;
    private Boolean isRequired;

}
