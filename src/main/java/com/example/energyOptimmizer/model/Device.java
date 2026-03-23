package com.example.energyOptimmizer.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "Devices")
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int deviceId;

    private String deviceType;

    private double powerRating;

    // Many devices belong to one user
    @ManyToOne
    @JoinColumn(name = "userId", nullable = false)
    private User user;

    // One device can have many energy logs
    @OneToMany(mappedBy = "device", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EnergyLog> energyLogs;

    public Device() {}

    public Device(String deviceType, double powerRating, User user) {
        this.deviceType = deviceType;
        this.powerRating = powerRating;
        this.user = user;
    }

    // Getters and Setters
    public int getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public double getPowerRating() {
        return powerRating;
    }

    public void setPowerRating(double powerRating) {
        this.powerRating = powerRating;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<EnergyLog> getEnergyLogs() {
        return energyLogs;
    }

    public void setEnergyLogs(List<EnergyLog> energyLogs) {
        this.energyLogs = energyLogs;
    }
}