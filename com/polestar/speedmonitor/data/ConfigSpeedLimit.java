package com.polestar.speedmonitor.data;

public class ConfigSpeedLimit {
    private final String customerId;
    private final int maxSpeed;
    private final String channelType;

    public ConfigSpeedLimit(String customerId, int maxSpeed, String channelType) {
        this.customerId = customerId;
        this.maxSpeed = maxSpeed;
        this.channelType = channelType;
      }

    public String getCustomerId() { 
        return customerId;
         }
    public int getMaxSpeed()
     { 
        return maxSpeed;
         }
    public String getChannelType()
     { 
        return channelType; 
     }
}
