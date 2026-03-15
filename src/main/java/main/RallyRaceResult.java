package main;
import java.util.LinkedHashMap;
import java.util.Map;

public class RallyRaceResult implements RaceResult{

    private String raceName;
    private String location;
    private Map<Driver, Integer> results;

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new LinkedHashMap<>();
    }

    @Override
    public String getRaceName() {
        return raceName;
    }

    @Override
    public String getLocation() {
        return location;
    }  
    
    @Override
    public void recordResult(Driver driver, int position, int points) {
        results.put(driver, points);
        driver.addPoints(points); //Single Responsibility: updates driver points after recording the result
    }

    @Override
    public int getDriverPoints(Driver driver) {
        return driver.getPoints();
    }

    @Override
    public Map<Driver, Integer> getResults() {
        return results;

    }
}


