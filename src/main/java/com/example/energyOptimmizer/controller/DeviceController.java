package com.example.energyOptimmizer.controller;

import com.example.energyOptimmizer.Service.DeviceService;
import com.example.energyOptimmizer.model.Device;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/devices")
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @PostMapping("/{userId}")
    public Device addDevice(@PathVariable int userId, @RequestBody Device device){
        return deviceService.addDevice(userId, device);
    }

    @GetMapping("/user/{userId}")
    public List<Device> getDevicesByUser(@PathVariable int userId){
        return deviceService.getDevicesByUser(userId);
    }
}