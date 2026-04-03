package com.HealthMonitorPortal.repository;

import com.HealthMonitorPortal.entity.HealthDataEntity;
import com.HealthMonitorPortal.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HealthDataRepository extends JpaRepository<HealthDataEntity, Long> {
    List<HealthDataEntity> findByUser(UserEntity user);
}
