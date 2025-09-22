package com.example.invocation;

import java.util.Arrays;
import com.example.builder.PizzaLombok;
import com.example.builder.PizzaLombok.PizzaBuilder;


public class InocationHandler {

    public static void main(String[] args) {
        PizzaBuilder pizzaBuilder = new PizzaBuilder()
                .addsize("medium")
                .addcrust("thinq")
                .addtoppings(Arrays.asList("olive", "spinach"))
                .addCheese(true)
                .addSauce(false);
        
        PizzaLombok pizzaLombok = pizzaBuilder.build();
        System.out.println("Created pizza: " + pizzaLombok);

    }

}
