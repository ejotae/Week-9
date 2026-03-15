package main;

import java.util.List;
import java.util.Map;


public class App 
{
    public static void main( String[] args )
    {
        //create the ChampionshipManager singleton
        ChampionshipManager manager = ChampionshipManager.getInstance();
        
        //create cars
        RallyCar toyotaGravel = new GravelCar("Toyota", "GR Yaris", 380, 10);
        RallyCar audiAsphalt = new AsphaltCar("Audi", "A6", 400, 15);
        
        //create and register drivers
        Driver ogier = new Driver("Sébastien Ogier", "France", toyotaGravel);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", toyotaGravel);
        Driver tanak = new Driver("Ott Tänak", "Estonia", audiAsphalt);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", audiAsphalt);
    
        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        // Simulate two races with different surfaces
        RaceResult finlandRally = new RallyRaceResult("Rally Finland", "Jyväskylä");
        finlandRally.recordResult(ogier, 1, 25);
        finlandRally.recordResult(tanak, 2, 18);
        finlandRally.recordResult(rovanpera, 3, 15);
        finlandRally.recordResult(neuville, 4, 12);
        manager.addRaceResult(finlandRally);

        //switching cars between races
        rovanpera.setCar(audiAsphalt);
        neuville.setCar(toyotaGravel);
        ogier.setCar(audiAsphalt);
        tanak.setCar(toyotaGravel);

        RaceResult monacoRally = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        monacoRally.recordResult(rovanpera, 1, 25);
        monacoRally.recordResult(neuville, 2, 18);
        monacoRally.recordResult(ogier, 3, 15);
        monacoRally.recordResult(tanak, 4, 12);
        manager.addRaceResult(monacoRally);

        //display championship results
        List<Driver> standings = ChampionshipManager.getDriverStandings();
        int pos = 1;
        for (Driver el : standings) {
            System.out.println(pos + ". " + el.getName() + " (" + el.getCountry() + "): " + el.getPoints() + " points");
            pos ++;
        }

        System.out.println();
        System.out.println("===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver();
        System.out.println(leader.getName() + " with " + leader.getPoints() + " points");

        System.out.println();
        System.out.println("===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total drivers: " + ChampionshipManager.totalDrivers);
        System.out.println("Total races: " + ChampionshipManager.totalRaces);
        System.out.println("Average points per driver: " + ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers()));
        System.out.println("Most successful country: " + ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship points: " + ChampionshipManager.getTotalChampionshipPoints());

        //display results for single races
        for (RaceResult res : manager.getRaceResults()) {
            System.out.println();
            System.out.println("Race: " + res.getRaceName() + " (" + res.getLocation() + ")");
            int pos_ = 1;
            for (Map.Entry<Driver, Integer> en : res.getResults().entrySet()) {
                System.out.println("Position " + pos_ + ": " + en.getKey().getName() + " - " + en.getValue()+ " points");
                pos_ ++;
            }
        }

        //display the performance calculations for different car types
        System.out.println();
        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + toyotaGravel.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + audiAsphalt.calculatePerformance());

    }
}
