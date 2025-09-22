package com.example.Decorator;

public class PizzaShop {
    public static void main(String[] args) {
        Pizza pizza = new BasePizza();                    // Base pizza
        pizza = new CheeseTopping(pizza);                       // Add cheese
        pizza = new OliveTopping(pizza);                        // Add olives

        System.out.println(pizza.getDescription());             // Base Pizza, Cheese, Olives
        System.out.println("Cost: $" + pizza.getCost());        
    }
}
