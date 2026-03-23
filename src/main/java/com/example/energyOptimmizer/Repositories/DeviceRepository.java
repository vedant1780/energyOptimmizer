package com.example.energyOptimmizer.Repositories;

import com.example.energyOptimmizer.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DeviceRepository extends JpaRepository<Device, Integer> {
    List<Device> findByUserUserId(int userId);
}
