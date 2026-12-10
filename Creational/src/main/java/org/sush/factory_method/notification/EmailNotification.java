package org.sush.factory_method.notification;

public class EmailNotification implements Notification{
    @Override
    public void prepare() {
        System.out.println("Sending email.............................");
    }
}
