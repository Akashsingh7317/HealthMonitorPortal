package com.HealthMonitorPortal.service;

import com.HealthMonitorPortal.entity.HealthDataEntity;
import com.HealthMonitorPortal.entity.UserEntity;
import com.HealthMonitorPortal.repository.HealthDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HealthDataService {

    @Autowired
    private HealthDataRepository repository;

    public HealthDataEntity saveHealthData(HealthDataEntity data) {
        return repository.save(data);
    }

    public List<HealthDataEntity> getHealthDataForUser(UserEntity user) {
        return repository.findByUser(user);
    }
}