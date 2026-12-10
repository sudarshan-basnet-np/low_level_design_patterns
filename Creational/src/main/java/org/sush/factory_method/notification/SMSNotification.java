package org.sush.factory_method.notification;

public class SMSNotification implements Notification{

    @Override
    public void prepare() {
        System.out.println("Sending SMS..............................");
    }
}
