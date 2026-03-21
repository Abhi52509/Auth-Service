package com.payflow.auth_service.dto;

import java.util.List;

import lombok.Data;

@Data
public class FeatureDTO {
    private String name;
    private List<String> permissions;
}