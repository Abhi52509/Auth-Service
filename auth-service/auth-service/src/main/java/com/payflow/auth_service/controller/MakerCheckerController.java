package com.payflow.auth_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.payflow.auth_service.common.ActionType;
import com.payflow.auth_service.entity.MakerChecker;
import com.payflow.auth_service.service.MakerCheckerService;
import java.util.List;

@RestController
@RequestMapping("/maker-checker")
@RequiredArgsConstructor
public class MakerCheckerController {

    private final MakerCheckerService service;

    // CREATE REQUEST
    @PostMapping("/create")
    public MakerChecker create(@RequestBody Object request) {
        return service.createRequest(request, ActionType.CREATE, "MODULE", 1L);
    }

    // GET PENDING
    @GetMapping("/pending")
    public List<MakerChecker> getPending() {
        return service.getPendingRequests();
    }

    // APPROVE
    @PostMapping("/approve/{id}")
    public MakerChecker approve(@PathVariable Long id) {
        return service.approve(id, 2L);
    }

    // REJECT
    @PostMapping("/reject/{id}")
    public MakerChecker reject(@PathVariable Long id) {
        return service.reject(id, 2L);
    }
}