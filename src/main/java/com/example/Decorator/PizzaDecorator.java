package com.example.Decorator;

public class PizzaDecorator implements Pizza {

    protected Pizza pizza; // HAS-A relationship(composition)

    public PizzaDecorator(Pizza pizza) {
        this.pizza = pizza;
    }

    public String getDescription() {
        return pizza.getDescription(); 
    }

    public double getCost() {
        return pizza.getCost(); 
    }
}

