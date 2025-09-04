package com.polestar.speedmonitor.notification;

public class AwsNotificationChannel implements NotificationChannel {
    @Override
    public void notifyClient(String message) {
        System.out.println("[AWS] Notify company: " + message);
         }

    @Override
    public void alertUser(String message) {
        System.out.println("[AWS] Alert user: " + message);
              }
         }
