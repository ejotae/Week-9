package main;
import java.util.Map;

public interface RaceResult {
    void recordResult(Driver driver, int position, int points); 
    public int getDriverPoints(Driver driver);
    Map<Driver, Integer> getResults();
    String getRaceName();
    String getLocation();
}
