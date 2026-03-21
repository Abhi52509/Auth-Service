package com.payflow.auth_service.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.payflow.auth_service.common.StatusType;
import com.payflow.auth_service.entity.MakerChecker;

import java.util.List;

public interface MakerCheckerRepository extends JpaRepository<MakerChecker, Long> {

    List<MakerChecker> findByStatus(StatusType status);

}
