package main;
// The child class
public class GravelCar extends RallyCar {
    
    public GravelCar(String make, String model, int horsepower) {
        super(make, model, horsepower); // Call the constructor of the parent class to initialize properties
    }

    @Override
    public double calculatePerformance() {
        return horsepower * 0.7;
    }
}