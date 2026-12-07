package com.skybook.service;
import com.skybook.notification.NotificationChannel;
public class NotificationService {
    private final NotificationChannel channel;
    public NotificationService(NotificationChannel channel) { this.channel = channel; }
    public void notify(String recipient, String message) { channel.send(recipient, message); }
}
