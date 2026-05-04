package ObserverDesignPattern.Classes;

import ObserverDesignPattern.Interface.Observer;

public class SMSService implements Observer {

    private String name;

    public SMSService(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + "youve recieved an SMS saying: " + message);
    }
}
