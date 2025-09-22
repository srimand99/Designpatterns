package com.example.Decorator;

public class OliveTopping  extends PizzaDecorator {
    public OliveTopping(Pizza pizza) {
        super(pizza);
    }

    public String getDescription() {
        return super.getDescription() + ", Olives";
    }

    public double getCost() {
        return super.getCost() + 2.00;
    }
}

