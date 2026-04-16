package StrategyDesignPattern.Classes;

import StrategyDesignPattern.Interface.QuackBehaviour;

public class Squeak implements QuackBehaviour {
    @Override
    public void quack() {
        System.out.println("Squeak");
    }
}
