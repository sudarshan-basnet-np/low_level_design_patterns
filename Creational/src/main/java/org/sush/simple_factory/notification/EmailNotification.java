package org.sush.simple_factory.notification;

public class EmailNotification implements Notification{
    @Override
    public void sendNotification() {
        System.out.println("Sending Email Notification");
    }
}
