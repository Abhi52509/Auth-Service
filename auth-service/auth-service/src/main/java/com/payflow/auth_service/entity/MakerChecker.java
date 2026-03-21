package com.payflow.auth_service.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

import com.payflow.auth_service.common.ActionType;
import com.payflow.auth_service.common.StatusType;

@Entity
@Table(name = "maker_checker")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MakerChecker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "action_type", nullable = false, length = 20)
    private ActionType actionType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusType status;

    @Column(name = "data", columnDefinition = "TEXT")
    private String data;   // JSON payload

    @Column(name = "entity_name", nullable = false, length = 50)
    private String entityName;

    @Column(name = "entity_id")
    private Long entityId;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    @Column(name = "approved_by")
    private Long approvedBy;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}