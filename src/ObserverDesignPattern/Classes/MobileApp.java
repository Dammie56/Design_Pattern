package ObserverDesignPattern.Classes;

import ObserverDesignPattern.Interface.Observer;

public class MobileApp implements Observer {

    private String username;

    public MobileApp(String username){
        this.username = username;
    }
    @Override
    public void update(String message) {
        System.out.println(username + " got push notification: " + message);
    }
}
