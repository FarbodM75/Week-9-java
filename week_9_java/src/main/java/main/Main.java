package main;
public class Main {

    public static void main(String[] args) {
        // Create the maanager system
        ChampionshipManager manager = ChampionshipManager.getInstance();

        // Creating cars for each type
        RallyCar gravelCar = new GravelCar("Toyota", "Yaris", 380);
        RallyCar asphaltCar = new AsphaltCar("Hyundai", "i20", 400);

        // Creating Drivers and assigning them car type (Gravel or Asphalt)
        Driver ogier = new Driver("Sébastien Ogier", "France", gravelCar);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", asphaltCar);
        Driver tanak = new Driver("Ott Tänak", "Estonia", gravelCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        // Register drivers to the manager system
        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        // Here we MAKE the positions of each driver and record it in recordResult() method of RallyRaceResult class
        // Race 1
        RallyRaceResult rallyFinland = new RallyRaceResult("Rally Finland (Jyväskylä)");

        rallyFinland.recordResult(ogier, 1);
        rallyFinland.recordResult(tanak, 2);
        rallyFinland.recordResult(rovanpera, 3);
        rallyFinland.recordResult(neuville, 4);

        manager.addRace(rallyFinland);

        // Race 2
        RallyRaceResult monteCarlo = new RallyRaceResult("Monte Carlo Rally (Monaco)");

        monteCarlo.recordResult(ogier, 1);
        monteCarlo.recordResult(neuville, 2);
        monteCarlo.recordResult(tanak, 3);
        monteCarlo.recordResult(rovanpera, 4);

        manager.addRace(monteCarlo);


        //Time to display everything!

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");

        int position = 1;
        for (Driver d : manager.getDrivers()) {
            System.out.println(position + ". " + d.getName() + " (" + d.getCountry() + "): " + d.getTotalPoints() + " points");
            position++;
        }

        Driver Winner = manager.getWinnerDriver();
        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        System.out.println(Winner.getName() + " with " + Winner.getTotalPoints() + " points");


        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipStatistics.totalDrivers(manager.getDrivers()));
        System.out.println("Total Races: " + manager.getRaces().size());
        System.out.println("Average Points Per Driver: " + ChampionshipStatistics.averagePoints(manager.getDrivers()));
        System.out.println("Total Championship Points: " + ChampionshipStatistics.totalPoints(manager.getDrivers()));


        System.out.println("\n===== RACE RESULTS =====");

        for (RallyRaceResult race : manager.getRaces()) {

                System.out.println("Race: " + race.getRaceName());

                for (int i = 0; i < race.getDrivers().size(); i++) {

                        Driver d = race.getDrivers().get(i);
                        int pts = race.getPoints().get(i);

                        System.out.println("Position " + (i + 1) + ": " +
                        d.getName() + " - " + pts + " points");
                }

                System.out.println();
        }

        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + gravelCar.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar.calculatePerformance());
    }
}