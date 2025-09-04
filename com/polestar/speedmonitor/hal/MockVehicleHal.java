package com.polestar.speedmonitor.hal;

import java.util.Random;

public class MockVehicleHal implements VehicleHal  {
    private final Random random = new Random();

    @Override
    public int getCurrentSpeed() {
        return 40 + random.nextInt(120);
                }
        }
