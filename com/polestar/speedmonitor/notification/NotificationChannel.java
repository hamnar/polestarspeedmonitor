package com.polestar.speedmonitor.notification;

public interface NotificationChannel {
    void notifyClient(String message);
    void alertUser(String message);
    }
