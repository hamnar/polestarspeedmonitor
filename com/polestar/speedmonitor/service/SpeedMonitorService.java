package com.polestar.speedmonitor.service;

import com.polestar.speedmonitor.data.CustomerConfigRepository;
import com.polestar.speedmonitor.data.SpeedLimitConfig;
import com.polestar.speedmonitor.hal.VehicleHal;
import com.polestar.speedmonitor.notification.*;

public class SpeedMonitorService {
    private final VehicleHal vehicleHal;
    private final CustomerConfigRepository repository;

    public SpeedMonitorService(VehicleHal vehicleHal, CustomerConfigRepository repository) {
        this.vehicleHal = vehicleHal;
        this.repository = repository;
    }

    public void monitor(String customerId) {
        SpeedLimitConfig config = repository.getConfig(customerId);
        if (config == null) {
            System.out.println("No config found for customer: " + customerId);
            return;
        }

        NotificationChannel channel = getChannel(config.getChannelType());

        int currentSpeed = vehicleHal.getCurrentSpeed();
        System.out.println("Current Speed: " + currentSpeed + " km/h");

        if (currentSpeed > config.getMaxSpeed()) {
            channel.notifyCompany("Customer " + customerId + " exceeded speed: " + currentSpeed);
            channel.alertUser("Warning! You exceeded your speed limit of " + config.getMaxSpeed());
        }
    }

    private NotificationChannel getChannel(String type) {
        switch (type) {
            case "FIREBASE": return new FirebaseNotificationChannel();
            case "AWS": return new AwsNotificationChannel();
            default: throw new IllegalArgumentException("Unknown channel type: " + type);
        }
    }
}
