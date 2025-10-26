package org.generator.controller;


import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.generator.dto.ModelDefinitionRequest;
import org.generator.dto.mapper.ModelMapper;
import org.generator.model.ModelDefinition;
import org.generator.service.CodeGeneratorService;
import org.generator.service.FileGenerator;
import org.generator.utils.ZipUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;


@RequestMapping("/api/")
@RestController
@Slf4j
public class FileGeneratorController {

    private final CodeGeneratorService codeGeneratorService;
    private final ModelMapper modelMapper;
    private final ZipUtils zipUtils;

    public FileGeneratorController(CodeGeneratorService codeGeneratorService, ModelMapper modelMapper, ZipUtils zipUtils) {
        this.codeGeneratorService = codeGeneratorService;
        this.modelMapper = modelMapper;
        this.zipUtils = zipUtils;
    }


    @PostMapping("/generate")
    public ResponseEntity<byte[]> generateFiles(@RequestBody @Valid ModelDefinitionRequest modelDefinitionRequest) throws IOException {
        ModelDefinition modelDefinition = modelMapper.toModelDefinition(modelDefinitionRequest);
        List<FileGenerator> fileGenerators = codeGeneratorService.generateCode(modelDefinition);
        byte[] zipBytes = zipUtils.compressFile(fileGenerators);
        log.info("inside the controller method in {}",FileGeneratorController.class);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.setContentDispositionFormData("attachment","crudProject.zip");
        headers.setContentLength(zipBytes.length);
        return ResponseEntity.ok()
                .headers(headers)
                .body(zipBytes);
    }
}
