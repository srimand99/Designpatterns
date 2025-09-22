package com.example.builder;

import java.util.List;
import java.util.Arrays;

public class PizzaLambokSimple {
    private String size;
    private String crust;
    private List<String> toppings;
    private boolean extraCheese;
    private boolean extraSauce;

    // Constructor
    public PizzaLambokSimple(String size, String crust, List<String> toppings, boolean extraCheese, boolean extraSauce) {
        this.size = size;
        this.crust = crust;
        this.toppings = toppings;
        this.extraCheese = extraCheese;
        this.extraSauce = extraSauce;
    }

    // Builder pattern implementation
    public static class Builder {
        private String size;
        private String crust;
        private List<String> toppings;
        private boolean extraCheese = false;
        private boolean extraSauce = false;

        public Builder size(String size) {
            this.size = size;
            return this;
        }

        public Builder crust(String crust) {
            this.crust = crust;
            return this;
        }

        public Builder toppings(List<String> toppings) {
            this.toppings = toppings;
            return this;
        }

        public Builder extraCheese(boolean extraCheese) {
            this.extraCheese = extraCheese;
            return this;
        }

        public Builder extraSauce(boolean extraSauce) {
            this.extraSauce = extraSauce;
            return this;
        }

        public PizzaLambokSimple build() {
            return new PizzaLambokSimple(size, crust, toppings, extraCheese, extraSauce);
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toString() {
        return "PizzaLambokSimple{" +
                "size='" + size + '\'' +
                ", crust='" + crust + '\'' +
                ", toppings=" + toppings +
                ", extraCheese=" + extraCheese +
                ", extraSauce=" + extraSauce +
                '}';
    }

    // Demo main
    public static void main(String[] args) {
        System.out.println("=== PizzaLambok Demo ===\n");

        PizzaLambokSimple veggie = PizzaLambokSimple.builder()
                .size("Medium")
                .crust("Thin")
                .toppings(Arrays.asList("Olives", "Onions"))
                .extraCheese(true)
                .build();

        PizzaLambokSimple meat = PizzaLambokSimple.builder()
                .size("Large")
                .crust("Thin")
                .toppings(Arrays.asList("Pepperoni", "Sausage"))
                .build();

        System.out.println(veggie);
        System.out.println(meat);
    }
}


