package com.example.builder;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

//all fields are final, making PizzaLombok immutable.

public class PizzaLombok{
    private  final String size;
    private  final String crust;
    private final List<String> toppings;
    private final boolean extraCheese ; // default value
    private final boolean extraSauce ;
    
    
   // Private constructor ensures Pizza objects can only be created via PizzaBuilder
    private PizzaLombok(PizzaBuilder builder) {
      this.size = builder.size;
      this.crust = builder.crust;
      this.toppings = builder.toppings;
      this.extraCheese = builder.extraCheese;
      this.extraSauce = builder.extraSauce;
  }
    @Override
    public String toString() {
        return "PizzaLombok{" +
                "size='" + size + '\'' +
                ", crust='" + crust + '\'' +
                ", toppings=" + toppings +
                ", extraCheese=" + extraCheese +
                ", extraSauce=" + extraSauce +
                '}';
    }


  //Inner static Builder class
    // With  manual builder, you can explicitly set default values like
    // with manual builder we can use  Validation
    public static class PizzaBuilder {
      public String size;
      public String crust;
      public List<String> toppings;
      public boolean extraCheese = true;  // Default value
      public boolean extraSauce = false;  // Default value

        public PizzaBuilder addSauce(boolean Sauce) {
          this.extraSauce = Sauce;
          return this;
        }
        public PizzaBuilder addCheese(boolean cheese) {
          this.extraCheese = cheese;
          return this;

        }
        public PizzaBuilder addtoppings(List<String> toppings) {
          if(toppings!=null){
            this.toppings = new ArrayList<>(toppings);
          }
          else{
            this.toppings = new ArrayList<>();
          }
          return this;
        }
        public PizzaBuilder addsize(String size){
        	List<String> allowedSizes = Arrays.asList("small", "medium", "large");
            if (!allowedSizes.contains(size.toLowerCase())) {
                throw new IllegalArgumentException("Invalid size. Allowed values: " + allowedSizes);
            }
          this.size =size;
          return this;
        }
        public PizzaBuilder addcrust(String crust){
          this.crust =crust;
          return this;
        }
        public PizzaLombok build() {
          return new PizzaLombok(this);
      }

      }




    // Full constructor
    // Demo main
/*
    public static void main(String[] args) {
        System.out.println("=== PizzaWithoutBuilder Demo1 ===\n");

        
          //can chain multiple method calls to make object creation
        PizzaLombok veggie = new PizzaLombok.PizzaBuilder().addSauce(true).addCheese(true).addtoppings(Arrays.asList("oolive","peas")).addsize("medium").addcrust("thin").build();
        PizzaLombok meat = new PizzaLombok.PizzaBuilder()
                .addsize("Large")
                .addcrust("Thick")
                .addtoppings(Arrays.asList("Pepperoni", "Bacon"))
                .build();


        System.out.println(veggie);
        System.out.println(meat);
        
    }

    */
  }