package ObserverDesignPattern.Classes;

import ObserverDesignPattern.Interface.Observer;

public class FraudDetectionService implements Observer {
    @Override
    public void update(String message) {
        System.out.println("Fraud check triggered: " + message);
    }
}
