package com.payflow.auth_service.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.payflow.auth_service.common.ActionType;
import com.payflow.auth_service.common.StatusType;
import com.payflow.auth_service.entity.MakerChecker;
import com.payflow.auth_service.exception.BaseException;
import com.payflow.auth_service.exception.ResourceNotFoundException;
import com.payflow.auth_service.repository.MakerCheckerRepository;
import com.payflow.auth_service.repository.ModuleRepository;

import lombok.RequiredArgsConstructor;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MakerCheckerService {

    private final MakerCheckerRepository makerCheckerrepo;
    private final ObjectMapper objectMapper;
    private final ModuleRepository moduleRepository;
    
    
    //  CREATE REQUEST
    public MakerChecker createRequest(Object request, ActionType actionType, String entityName, Long userId) {
        try {
            MakerChecker mc = MakerChecker.builder()
                    .actionType(actionType)
                    .status(StatusType.PENDING)
                    .entityName(entityName)
                    .data(objectMapper.writeValueAsString(request))
                    .createdBy(userId)
                    .createdAt(LocalDateTime.now())
                    .build();

            return makerCheckerrepo.save(mc);
        } catch (Exception e) {
            throw new RuntimeException("Error while saving maker request", e);
        }
    }

    //  GET ALL PENDING
    public List<MakerChecker> getPendingRequests() {
        return makerCheckerrepo.findByStatus(StatusType.PENDING);
    }

    //  APPROVE
    public MakerChecker approve(Long id, Long approverId) {
    	MakerChecker mc = makerCheckerrepo.findById(id).orElseThrow(() -> new BaseException("Request not found", "NOT_FOUND", HttpStatus.NOT_FOUND));

        if (mc.getStatus() != StatusType.PENDING) 
        	throw new BaseException("Already processed", "ALREADY_PROCESSED", HttpStatus.CONFLICT);
       
        try { // ENTITY BASED INSERT
            switch (mc.getEntityName()) {

            case "MODULE":
                    Module module = objectMapper.readValue(mc.getData(), Module.class);
                    moduleRepository.save(module);
                    break;

                default:
                    throw new BadRequestException("Invalid entity type");
            }

            // UPDATE MAKER-CHECKER STATUS
            mc.setStatus(StatusType.APPROVED);
            mc.setApprovedBy(approverId);
            mc.setUpdatedAt(LocalDateTime.now());

            return makerCheckerrepo.save(mc);

        } catch (Exception e) {
            throw new RuntimeException("Error while approving request", e);
        }
    }

    // REJECT
    public MakerChecker reject(Long id, Long approverId) {
        MakerChecker mc = makerCheckerrepo.findById(id).orElseThrow(() -> new BaseException("Request not found", "NOT_FOUND", HttpStatus.NOT_FOUND));
        
        if (mc.getStatus() != StatusType.PENDING) 
        	throw new BaseException("Already processed", "ALREADY_PROCESSED", HttpStatus.CONFLICT);
        
        mc.setStatus(StatusType.REJECTED);
        mc.setApprovedBy(approverId);
        mc.setUpdatedAt(LocalDateTime.now());
        return makerCheckerrepo.save(mc);
    }
}