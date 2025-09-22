package com.example.Decorator;

public class CheeseTopping  extends PizzaDecorator{

    public CheeseTopping(Pizza pizza) {
        super(pizza);
    }

    public String getDescription() {
        return super.getDescription() + ", Cheese";
    }

    public double getCost() {
        return super.getCost() + 1.50;
    }
}
