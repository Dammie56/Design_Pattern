package FactoryDesignPattern.Class;

public class NYStyleCheesePizza extends Pizza{
    public NYStyleCheesePizza(){
        name = "NY Style Sauce and Cheese Pizza";
        sauce = "Pepperoni sauce";
        dough = "Thin crust dough";

        toppings.add("Grated Reggiano Cheese");
    }
}
