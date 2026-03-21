package com.payflow.auth_service.dto;

import java.util.List;

import lombok.Data;

@Data
public class ModuleRequestDTO {
    private String module;
    private List<FeatureDTO> features;
}
