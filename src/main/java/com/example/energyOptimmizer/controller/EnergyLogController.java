package com.example.energyOptimmizer.controller;

import com.example.energyOptimmizer.Service.EnergyLogService;
import com.example.energyOptimmizer.model.EnergyLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/logs")
public class EnergyLogController {

    @Autowired
    private EnergyLogService energyLogService;

    @PostMapping("/{deviceId}")
    public EnergyLog addLog(@PathVariable int deviceId, @RequestBody EnergyLog log){
        return energyLogService.addLog(deviceId, log);
    }

    @GetMapping("/predict/{deviceId}")
    public double predictNextDay(@PathVariable int deviceId){
        return energyLogService.predictNextDayUsage(deviceId);
    }
}