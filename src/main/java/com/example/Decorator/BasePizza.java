package com.example.Decorator;

public class BasePizza implements Pizza {

        public String getDescription() {
            return "Margherita Pizza";
        }
    
        public double getCost() {
            return 5.00;
        }
}
