package main;
public class GravelCar extends RallyCar {
    private double suspensionTravel;

    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower);
        this.suspensionTravel = suspensionTravel;
    }

    public double getSuspensionTravel() {
        return this.suspensionTravel;
    }

    //returns performance based on a specific algorithm
    @Override
    public double calculatePerformance() {
        return Horsepower() * Math.round(Math.pow(getSuspensionTravel(), 0.5) * 100.0) / 100.0;
    }
}
