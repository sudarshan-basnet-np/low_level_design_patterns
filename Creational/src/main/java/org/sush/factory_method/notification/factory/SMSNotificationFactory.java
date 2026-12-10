package org.sush.factory_method.notification.factory;

import org.sush.factory_method.notification.Notification;
import org.sush.factory_method.notification.SMSNotification;

public class SMSNotificationFactory extends NotificationFactory{

    @Override
    public Notification createNotification(String notificationType) {
        return switch (notificationType) {
            case "SMS" -> new SMSNotification();
            default -> throw new RuntimeException("Invalid Notification Type");
        };
    }
}
