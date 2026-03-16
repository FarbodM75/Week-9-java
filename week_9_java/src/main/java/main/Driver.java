package main;

public class Driver {
    String name;
    String country;
    int totalPoints;
    RallyCar car; // Each driver has a car which is of type RallyCar (can be GravelCar or AsphaltCar)

    // Constructor to initialize driver properties
    public Driver(String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.car = car;
        this.totalPoints = 0;
    }

    // Getters for driver properties
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public RallyCar getCar() {
        return car;
    }
    // setters
    // It looks like this because the car type will come from RallyCar 
    public void setCar(RallyCar car) {
        this.car = car;
    }
    // Adds points based on position which is in RallyRaceResult.java
    public void addPoints(int points) {
        this.totalPoints += points;
    }
}
