package ObserverDesignPattern.Classes;

import ObserverDesignPattern.Interface.Observer;

public class EmailService implements Observer {

    private String name;

    public EmailService(String name) {
        this.name = name;
    }
    @Override
    public void update(String message) {
        System.out.println(name + " recieved an email " + message);
    }
}
