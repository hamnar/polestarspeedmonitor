package com.polestar.speedmonitor.notification;

public class FirebaseNotificationChannel implements NotificationChannel {
    @Override
    public void notifyClient(String message) {
        System.out.println("[FIREBASE] Notify company: " + message);
        }

    @Override
    public void alertUser(String message) {
        System.out.println("[FIREBASE] Alert user: " + message);
         }
        }
