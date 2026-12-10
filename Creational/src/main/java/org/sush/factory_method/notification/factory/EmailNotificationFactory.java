package org.sush.factory_method.notification.factory;

import org.sush.factory_method.notification.EmailNotification;
import org.sush.factory_method.notification.Notification;

public class EmailNotificationFactory extends NotificationFactory{

    @Override
    public Notification createNotification(String notificationType) {
        return switch (notificationType) {
          case "EMAIL" -> new EmailNotification();
            default -> throw new RuntimeException("Invalid notification type");
        };
    }
}
