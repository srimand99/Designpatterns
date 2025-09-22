package com.example.builder;

import java.util.ArrayList;
import java.util.List;

public class PizzaWithoutBuilder {
    private final String size;
    private final String crust;
    private List<String> toppings;
    private boolean extraCheese ; // default value
    private boolean extraSauce ; // default value

    // Full constructor
    public PizzaWithoutBuilder(String size, List<String> toppings, String crust, boolean extraCheese, boolean extraSauce) {
        this.size = size;
        this.toppings = toppings != null ? new ArrayList<>(toppings) : new ArrayList<>();
        this.crust = crust != null ? crust : "Normal";
        this.extraCheese = extraCheese;
        this.extraSauce = extraSauce;
    }

    // Constructor with size & toppings
    public PizzaWithoutBuilder(String size, List<String> toppings) {
        this.size = size;
        this.toppings = toppings != null ? new ArrayList<>(toppings) : new ArrayList<>();
    }

    // Constructor with size, toppings & extraCheese
    public PizzaWithoutBuilder(String size, List<String> toppings, boolean extraCheese) {
        this.size = size;
        this.toppings = toppings != null ? new ArrayList<>(toppings) : new ArrayList<>();
        this.crust = "Normal";
        this.extraCheese = extraCheese;
        this.extraSauce = false;
    }

    // Constructor with size, toppings, extraCheese & extraSauce
    public PizzaWithoutBuilder(String size, List<String> toppings, boolean extraCheese, boolean extraSauce) {
        this.size = size;
        this.toppings = toppings != null ? new ArrayList<>(toppings) : new ArrayList<>();
        this.crust = "Normal";
        this.extraCheese = extraCheese;
        this.extraSauce = extraSauce;
    }

    // Constructor with size, toppings & crust
    public PizzaWithoutBuilder(String size, List<String> toppings, String crust) {
        this.size = size;
        this.toppings = toppings != null ? new ArrayList<>(toppings) : new ArrayList<>();
        this.crust = crust != null ? crust : "Normal";
        this.extraCheese = true;
        this.extraSauce = false;
    }

    // Default no-argument constructor
    public PizzaWithoutBuilder() {
        this.size = "Medium";
        this.crust = "Normal";
        this.toppings = new ArrayList<>();
        this.extraCheese = true;
        this.extraSauce = false;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pizza: ").append(size).append(" ").append(crust).append(" crust");
        if (!toppings.isEmpty()) sb.append(" with ").append(String.join(", ", toppings));
        if (extraCheese) sb.append(" + Extra Cheese");
        if (extraSauce) sb.append(" + Extra Sauce");
        return sb.toString();
    }

    // Demo main
    public static void main(String[] args) {
        System.out.println("=== PizzaWithoutBuilder Demo ===\n");

        PizzaWithoutBuilder simple = new PizzaWithoutBuilder();
        List<String> topping = List.of("Olives", "Onions");
        PizzaWithoutBuilder withToppings = new PizzaWithoutBuilder("Medium", topping);
        toppping.add
        PizzaWithoutBuilder cheesePizza = new PizzaWithoutBuilder("Large", List.of("Pepperoni"), true);
        PizzaWithoutBuilder deluxe = new PizzaWithoutBuilder("Large", List.of("Pepperoni", "Mushrooms"), true, true);
        PizzaWithoutBuilder customCrust = new PizzaWithoutBuilder("Small", List.of("Tomatoes"), "Thin Crust");

        System.out.println(simple);
        System.out.println(withToppings);
        System.out.println(cheesePizza);
        System.out.println(deluxe);
        System.out.println(customCrust);
    }
}
