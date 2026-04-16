package StrategyDesignPattern.Classes;

import StrategyDesignPattern.Interface.FlyBehaviour;

public class FlyNoWay implements FlyBehaviour {
    @Override
    public void fly() {
        System.out.println("Do nothing, can't fly!!!");
    }
}
