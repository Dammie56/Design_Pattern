package FactoryDesignPattern.Class;

import FactoryDesignPattern.Interface.NotificationChannelInterface;

public class SMS implements NotificationChannelInterface {
    @Override
    public void send(String message, String reciever) {
        System.out.println("Here's your SMS the message to send");
    }
}
