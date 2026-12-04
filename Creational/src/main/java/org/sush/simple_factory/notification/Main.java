package org.sush.simple_factory.notification;

public class Main {

    static void main (String[] args) {

        String notificationType = "EMAIL";

        NotificationFactory notificationFactory = new NotificationFactory();
        Notification notification = notificationFactory.getNotification(notificationType);
        notification.sendNotification();

    }
}
