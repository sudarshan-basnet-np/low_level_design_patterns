package org.sush.simple_factory.notification;

public class SMSNotification implements Notification{
    @Override
    public void sendNotification() {
        System.out.println("Sending SMS notification");
    }
}
