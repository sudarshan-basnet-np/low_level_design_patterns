package org.sush.simple_factory.notification;

public class PushNotification implements Notification{

    @Override
    public void sendNotification() {
        System.out.println("Sending in-app notification");
    }
}
