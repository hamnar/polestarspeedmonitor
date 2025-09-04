package com.polestar.speedmonitor;

import com.polestar.speedmonitor.data.*;
import com.polestar.speedmonitor.hal.*;
import com.polestar.speedmonitor.service.SpeedMonitorService;

public class AppMain {
    public static void main(String[] args) {
        CustomerConfigRepository repo = new CustomerConfigRepository();
        repo.addConfig(new ConfigSpeedLimit("custA", 100, "FIREBASE"));
        repo.addConfig(new ConfigSpeedLimit("custB", 120, "AWS"));

        VehicleHal hal = new MockVehicleHal();
        SpeedMonitorService service = new SpeedMonitorService(hal, repo);

        service.monitor("custA");
        service.monitor("custB");
    }
}
