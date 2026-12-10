package org.sush.factory_method.notification;

import org.sush.factory_method.notification.factory.EmailNotificationFactory;
import org.sush.factory_method.notification.factory.NotificationFactory;
import org.sush.factory_method.notification.factory.SMSNotificationFactory;

public class Main {

    static void main(String[] args) {

        NotificationFactory notificationFactory;

        String notificationFactoryObject = "SMS";
        String notificationType = "SMS";

        if(notificationFactoryObject.equals("SMS")) {
            notificationFactory = new SMSNotificationFactory();
        } else if(notificationFactoryObject.equals("EMAIL")) {
            notificationFactory = new EmailNotificationFactory();
        } else throw new RuntimeException("Invalid notification type");

        Notification notification = notificationFactory.createNotification(notificationType);
        notification.prepare();

    }
}
