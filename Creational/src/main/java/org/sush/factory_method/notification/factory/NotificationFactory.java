package org.sush.factory_method.notification.factory;

import org.sush.factory_method.notification.Notification;

public abstract class NotificationFactory {

    public abstract Notification createNotification(String notificationType) ;
}
