package main;
// The child class
public class AsphaltCar extends RallyCar {

    public AsphaltCar(String make, String model, int horsepower) {
        super(make, model, horsepower); // Call the constructor of the parent class to initialize properties
    }

    @Override
    public double calculatePerformance() {
        return horsepower * 0.9;
    }
}