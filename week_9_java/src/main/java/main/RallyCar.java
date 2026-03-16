package main;
// This is the parent class for different types of rally cars
public abstract class RallyCar {
    //Create an abstract RallyCar class with basic properties
    String make;
    String model;
    int horsepower;
    // Constructor
    public RallyCar(String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }
    public abstract double calculatePerformance();
    
}