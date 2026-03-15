package main;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ChampionshipStatistics {

    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        double total = ChampionshipManager.getTotalChampionshipPoints();
        return total / ChampionshipManager.totalDrivers;
    }

    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        Map<String, Integer> info = new LinkedHashMap<>();
        for (Driver driver : drivers) {
            if (!info.containsKey(driver.getCountry())) {
                info.put(driver.getCountry(), driver.getPoints());
            } else {
                info.put(driver.getCountry(), info.get(driver.getCountry()) + driver.getPoints());
            }
        }

        int maxpoints = -1;
        String bestcountry = "";
        for(Map.Entry<String, Integer> mapElement : info.entrySet()) {
            int value = (int)mapElement.getValue();
            if (value >= maxpoints) {
                maxpoints = value;
                bestcountry = mapElement.getKey();
            }
        }

        return bestcountry;
    }

    public static int getTotalRacesHeld() {
        return ChampionshipManager.totalRaces;
    }
    
}
