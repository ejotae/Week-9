package main;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

//Implements the Singleton pattern, maintains lists of drivers and race results
public class ChampionshipManager {
    private static ChampionshipManager instance;
    private List<Driver> drivers;
    private List<RaceResult> races;

    //update the total values
    public static int totalDrivers;
    public static int totalRaces;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers ++;
    }

    public void addRaceResult(RaceResult result) {
        races.add(result);
        totalRaces ++;

    }

    public List<Driver> getDrivers() {
        return drivers;
    }

    public List<RaceResult> getRaceResults() {
        return races;
    }

    //Static methods accessing the singleton's data
    public static List<Driver> getDriverStandings() {
        return getInstance().drivers.stream()
        .sorted((d1, d2) -> Integer.compare(d2.getPoints(), d1.getPoints()))
        .collect(Collectors.toList());

    }

    public static Driver getLeadingDriver() {
        List<Driver> standings = getDriverStandings();
        if (standings.isEmpty())
            return null;
        return standings.get(0);
    }

    public static int getTotalChampionshipPoints() {
        int totalpoints = 0;
        for (Driver driver : getInstance().getDrivers()) {
            totalpoints += driver.getPoints();
        }
        return totalpoints;
    }
}