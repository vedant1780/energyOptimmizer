package com.example.energyOptimmizer.Service;

import com.example.energyOptimmizer.Repositories.DeviceRepository;
import com.example.energyOptimmizer.Repositories.EnergyLogRepository;
import com.example.energyOptimmizer.model.Device;
import com.example.energyOptimmizer.model.EnergyLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EnergyLogService {

    @Autowired
    private EnergyLogRepository energyLogRepository;

    @Autowired
    private DeviceRepository deviceRepository;

    public EnergyLog addLog(int deviceId, EnergyLog log){
        Device device = deviceRepository.findById(deviceId).orElse(null);
        if(device == null) return null;
        log.setDevice(device);
        return energyLogRepository.save(log);
    }

    public List<EnergyLog> getLogs(int deviceId, LocalDateTime start, LocalDateTime end){
        return energyLogRepository.findByDeviceDeviceIdAndTimestampBetween(deviceId, start, end);
    }

    // Simple rule-based prediction: average of last 7 days
    public double predictNextDayUsage(int deviceId){
        LocalDateTime end = LocalDateTime.now();
        LocalDateTime start = end.minusDays(7);
        List<EnergyLog> logs = energyLogRepository.findByDeviceDeviceIdAndTimestampBetween(deviceId, start, end);
        if(logs.isEmpty()) return 0;
        double sum = 0;
        for(EnergyLog log : logs){
            sum += log.getEnergyConsumed();
        }
        return sum / logs.size();
    }
}