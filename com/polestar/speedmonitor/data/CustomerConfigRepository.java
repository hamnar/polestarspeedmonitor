package com.polestar.speedmonitor.data;

import java.util.HashMap;
import java.util.Map;

public class CustomerConfigRepository {
    private final Map<String, ConfigSpeedLimit> mConfigs = new HashMap<>();

    public void addConfig(ConfigSpeedLimit config) {
        mConfigs.put(config.getCustomerId(), config);
    }

    public ConfigSpeedLimit getConfig(String customerId) {
        return mConfigs.get(customerId);
    }
}
