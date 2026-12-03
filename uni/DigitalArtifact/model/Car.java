package model;

// Holds one car's name and price together

public class Car {

    private String name;
    private double price;

    // Constructor: runs when you write new Car(...)
    public Car(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}