package com.payflow.auth_service.service;

import org.springframework.stereotype.Service;

import com.payflow.auth_service.common.ActionType;
import com.payflow.auth_service.dto.ModuleRequestDTO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ModuleService {

    private final MakerCheckerService makerCheckerService;

    // CREATE
    public String createModule(ModuleRequestDTO request) {
        makerCheckerService.createRequest(request,ActionType.CREATE,"MODULE", 1L);
        return "Module request sent for approval";
    }

    // UPDATE
    public String updateModule(Long id, ModuleRequestDTO request) {
        makerCheckerService.createRequest(request,ActionType.UPDATE,"MODULE", 1L);
        return "Update request sent for approval";
    }

    // DELETE
    public String deleteModule(Long id) {
        makerCheckerService.createRequest(id,ActionType.DELETE,"MODULE",1L);
        return "Delete request sent for approval";
    }
}