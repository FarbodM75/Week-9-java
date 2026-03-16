package main;

import java.util.List;

public class ChampionshipStatistics {
    // Calculate average points of all drivers
    public static double averagePoints(List<Driver> drivers) {
        int total = drivers.stream().mapToInt(Driver::getTotalPoints).sum();
        return (double) total / drivers.size();
    }
    // Calculate total points of all drivers
    public static int totalPoints(List<Driver> drivers) {
        return drivers.stream().mapToInt(Driver::getTotalPoints).sum();
    }
    // Calculate total number of drivers
    public static int totalDrivers(List<Driver> drivers) {
        return drivers.size();
    }
}
