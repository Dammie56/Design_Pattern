package StrategyDesignPattern.Classes;

import StrategyDesignPattern.Interface.FlyBehaviour;

public class FlyWithWings implements FlyBehaviour {
    @Override
    public void fly() {
        System.out.println("Implement duck flying!!!!");
    }
}
