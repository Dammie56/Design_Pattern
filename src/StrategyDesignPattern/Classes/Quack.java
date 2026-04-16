package StrategyDesignPattern.Classes;

import StrategyDesignPattern.Interface.QuackBehaviour;

public class Quack implements QuackBehaviour {
    @Override
    public void quack() {
        System.out.println("Implement duck quacking");
    }
}
