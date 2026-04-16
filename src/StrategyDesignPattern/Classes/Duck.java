package StrategyDesignPattern.Classes;

import StrategyDesignPattern.Interface.FlyBehaviour;
import StrategyDesignPattern.Interface.QuackBehaviour;

public abstract class Duck {


  /*Declare two reference variables
  for the behavior interface types.
  All duck subclasses (in the same
  package) inherit these.*/
 QuackBehaviour quackBehaviour;
 FlyBehaviour flyBehaviour;

 public Duck(){

 }
 public abstract void display();


 public void performQuack(){
     quackBehaviour.quack();
 }

 public void performFly(){
     flyBehaviour.fly();
 }

 public void swim(){
     System.out.println("All Ducks can swim");
 }

 public void setFlyBehaviour(FlyBehaviour flyBehaviour1){
     flyBehaviour = flyBehaviour1;
 }

 public  void setQuackBehaviour(QuackBehaviour quackBehaviour1){
     quackBehaviour = quackBehaviour1;
 }
}
