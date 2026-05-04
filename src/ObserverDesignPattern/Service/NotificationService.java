package ObserverDesignPattern.Service;

import ObserverDesignPattern.Interface.Observer;
import ObserverDesignPattern.Interface.Subject;

import java.util.ArrayList;
import java.util.List;

public class NotificationService implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private String message;

    @Override
    public void subscribe(Observer observer) {
        observers.add(observer);

    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);

    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(message);
        }

    }

    public void setMessage(String message) {
        this.message = message;
        notifyObservers();
    }
}
