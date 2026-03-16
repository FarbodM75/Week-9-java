package main;
import java.util.ArrayList;

// This class implements the RaceResult interface to record the results of each race and calculate points for each driver based on their position
public class RallyRaceResult implements RaceResult {

    // Each race has a name, a list of drivers who participated, and the points they earned in that race
    private String raceName;
    private ArrayList<Driver> drivers = new ArrayList<>();
    private ArrayList<Integer> points = new ArrayList<>();

    // Constructor to initialize the race name
    public RallyRaceResult(String raceName) {
        this.raceName = raceName;
    }

    @Override // This method records the result of a driver based on their position and assigns points accordingly (1st: 25 pts, 2nd: 18 pts, 3rd: 15 pts, 4th: 12 pts)
    public void recordResult(Driver driver, int position) {

        int pts = 0;

        if (position == 1) pts = 25;
        else if (position == 2) pts = 18;
        else if (position == 3) pts = 15;
        else if (position == 4) pts = 12;

        driver.addPoints(pts);

        drivers.add(driver);
        points.add(pts);
    }
    // Getters for race name, drivers, and points
    public String getRaceName() {
        return raceName;
    }

    public ArrayList<Driver> getDrivers() {
        return drivers;
    }

    public ArrayList<Integer> getPoints() {
        return points;
    }
}