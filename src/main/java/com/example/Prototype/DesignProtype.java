package com.example.Prototype;

import java.util.ArrayList;
import java.util.List;

// 1. Prototype Interface
interface Shape {
    Shape clone();
    void draw();
    void setColor(String color);
}

// 2. Concrete Prototype - Circle
class Circle implements Shape {
    private String color;
    private int radius;
    
    public Circle() {
        this.color = "Red";
        this.radius = 10;
    }
    
    // Copy constructor for cloning
    private Circle(Circle original) {
        this.color = original.color;
        this.radius = original.radius;
    }
    
    @Override
    public Shape clone() {
        return new Circle(this);
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " circle with radius " + radius);
    }
    
    @Override
    public void setColor(String color) {
        this.color = color;
    }
    
    public void setRadius(int radius) {
        this.radius = radius;
    }
}

// 3. Concrete Prototype - Rectangle
class Rectangle implements Shape {
    private String color;
    private int width;
    private int height;
    
    public Rectangle() {
        this.color = "Blue";
        this.width = 20;
        this.height = 15;
    }
    
    // Copy constructor for cloning
    private Rectangle(Rectangle original) {
        this.color = original.color;
        this.width = original.width;
        this.height = original.height;
    }
    
    @Override
    public Shape clone() {
        return new Rectangle(this);
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " rectangle " + width + "x" + height);
    }
    
    @Override
    public void setColor(String color) {
        this.color = color;
    }
    
    public void setDimensions(int width, int height) {
        this.width = width;
        this.height = height;
    }
}

// 4. Shape Registry - Manages prototypes
class ShapeRegistry {
    private static java.util.Map<String, Shape> shapes = new java.util.HashMap<>();
    
    static {
        // Register default shapes
        shapes.put("circle", new Circle());
        shapes.put("rectangle", new Rectangle());
    }
    
    public static Shape getShape(String type) {
        Shape prototype = shapes.get(type);
        if (prototype != null) {
            return prototype.clone();
        }
        return null;
    }
    
    public static void addShape(String name, Shape shape) {
        shapes.put(name, shape);
    }
}

// 5. Main Demo Class
public class DesignProtype {
    
    public static void main(String[] args) {
        System.out.println("=== SIMPLE PROTOTYPE PATTERN DEMO ===\n");
        
        // Create shapes from prototypes
        System.out.println("1. Creating shapes from prototypes:");
        
        // Clone a circle
        Circle circle1 = (Circle) ShapeRegistry.getShape("circle");
        circle1.setColor("Green");
        circle1.setRadius(15);
        circle1.draw();
        
        // Clone another circle
        Circle circle2 = (Circle) ShapeRegistry.getShape("circle");
        circle2.setColor("Yellow");
        circle2.setRadius(25);
        circle2.draw();
        
        // Clone a rectangle
        Rectangle rect1 = (Rectangle) ShapeRegistry.getShape("rectangle");
        rect1.setColor("Purple");
        rect1.setDimensions(30, 20);
        rect1.draw();
        
        // Clone another rectangle
        Rectangle rect2 = (Rectangle) ShapeRegistry.getShape("rectangle");
        rect2.setColor("Orange");
        rect2.setDimensions(40, 25);
        rect2.draw();
        
        System.out.println("\n2. Demonstrating independence:");
        System.out.println("Circle1 radius: " + ((Circle)circle1).radius);
        System.out.println("Circle2 radius: " + ((Circle)circle2).radius);
        System.out.println("They are independent objects!\n");
        
        System.out.println("3. Adding custom prototype:");
        // Create a custom circle
        Circle customCircle = new Circle();
        customCircle.setColor("Pink");
        customCircle.setRadius(50);
        ShapeRegistry.addShape("big-circle", customCircle);
        
        // Use the custom prototype
        Circle bigCircle = (Circle) ShapeRegistry.getShape("big-circle");
        bigCircle.draw();
        
        System.out.println("\n=== PROTOTYPE PATTERN BENEFITS ===");
        System.out.println("✓ Fast object creation (no expensive initialization)");
        System.out.println("✓ Easy to add new types at runtime");
        System.out.println("✓ Reduces subclassing");
        System.out.println("✓ Useful for creating many similar objects");
    }
}
