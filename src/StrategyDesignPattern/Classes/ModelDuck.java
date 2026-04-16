package StrategyDesignPattern.Classes;

public class ModelDuck extends Duck{
   public ModelDuck(){
       flyBehaviour = new FlyNoWay();
       quackBehaviour = new Quack();
   }

    @Override
    public void display() {
        System.out.println("I am a model Duck");
    }
}
