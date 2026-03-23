package com.example.energyOptimmizer.Repositories;

import com.example.energyOptimmizer.model.EnergyLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EnergyLogRepository extends JpaRepository<EnergyLog, Integer> {
    List<EnergyLog> findByDeviceDeviceIdAndTimestampBetween(int deviceId, LocalDateTime start, LocalDateTime end);
}