package StrategyDesignPattern.Classes;

import StrategyDesignPattern.Interface.QuackBehaviour;

public class MuteQuack implements QuackBehaviour {
    @Override
    public void quack() {
        System.out.println("<<Sillence>>");
    }
}
