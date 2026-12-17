package com.designpatterns.creational.factorymethod;

public class AbstractMethod {
    public static void main(String[] args) {
        NotificationFactory notificationFactory;

        notificationFactory = new SmsFactory();
        notificationFactory.notifyUser();

        notificationFactory = new EmailFactory();
        notificationFactory.notifyUser();

    }

}

interface Notification {
    public void send();
}

class SmsNotification implements Notification {
    @Override
    public void send() {
        System.out.println("send SMS");
    }
}

class EmailNotification implements Notification {
    @Override
    public void send() {
        System.out.println("send email");
    }
}

abstract class NotificationFactory {
    public abstract Notification createNotification();

    public void notifyUser() {
        createNotification().send();
    }
}

class SmsFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new SmsNotification();
    }
}

class EmailFactory extends NotificationFactory {

    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}
