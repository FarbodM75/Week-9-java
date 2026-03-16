package main;

import java.util.ArrayList;
import java.util.List;

public class ChampionshipManager {
    
    private static ChampionshipManager instance; // Static - Singleton instance to ensure only one manager exists
    private List<Driver> drivers = new ArrayList<>();
    private List<RallyRaceResult> races = new ArrayList<>();

    private ChampionshipManager() {}
    // Singleton class - only one instance of ChampionshipManager can exist
    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addRace(RallyRaceResult race) {
        races.add(race);
    }
    // Get List of drivers
    public List<Driver> getDrivers() {
        return drivers;
    }
    // Get List of races
    public List<RallyRaceResult> getRaces() {
        return races;
    }
    // Get the winner of the championship based on total points
    public Driver getWinnerDriver() {
        return drivers.stream()
                .max((d1, d2) -> d1.getTotalPoints() - d2.getTotalPoints())
                .orElse(null);
    }
}