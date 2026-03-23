package com.example.energyOptimmizer.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "EnergyLogs")
public class EnergyLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int logId;

    // Many EnergyLogs belong to one Device
    @ManyToOne
    @JoinColumn(name = "deviceId", nullable = false)
    private Device device;

    // Timestamp of the energy log
    private LocalDateTime timestamp;

    // Energy consumed in kWh
    private double energyConsumed;

    // Default constructor (required by JPA)
    public EnergyLog() {}

    // Constructor for convenience
    public EnergyLog(Device device, LocalDateTime timestamp, double energyConsumed) {
        this.device = device;
        this.timestamp = timestamp;
        this.energyConsumed = energyConsumed;
    }

    // Getters and Setters

    public int getLogId() {
        return logId;
    }

    public void setLogId(int logId) {
        this.logId = logId;
    }

    public Device getDevice() {
        return device;
    }

    public void setDevice(Device device) {
        this.device = device;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public double getEnergyConsumed() {
        return energyConsumed;
    }

    public void setEnergyConsumed(double energyConsumed) {
        this.energyConsumed = energyConsumed;
    }
}