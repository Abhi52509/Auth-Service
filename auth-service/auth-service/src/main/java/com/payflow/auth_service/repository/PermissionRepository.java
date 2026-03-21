package com.payflow.auth_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.payflow.auth_service.entity.Permission;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {}