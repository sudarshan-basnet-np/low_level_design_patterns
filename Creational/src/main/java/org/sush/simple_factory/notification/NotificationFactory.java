package org.sush.simple_factory.notification;

public class NotificationFactory {

    public Notification getNotification(String type){
        return switch (type) {
            case "IN_APP" -> new PushNotification();
            case "EMAIL" -> new EmailNotification();
            case "SMS" -> new SMSNotification();
            default -> throw new RuntimeException("Invalid notification : " + type);
        };
    }
}
