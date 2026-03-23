package com.example.energyOptimmizer.Service;

import com.example.energyOptimmizer.Repositories.DeviceRepository;
import com.example.energyOptimmizer.Repositories.UserRepository;
import com.example.energyOptimmizer.model.Device;
import com.example.energyOptimmizer.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private UserRepository userRepository;

    public Device addDevice(int userId, Device device){
        User user = userRepository.findById(userId).orElse(null);
        if(user == null) return null;
        device.setUser(user);
        return deviceRepository.save(device);
    }

    public List<Device> getDevicesByUser(int userId){
        return deviceRepository.findByUserUserId(userId);
    }
}