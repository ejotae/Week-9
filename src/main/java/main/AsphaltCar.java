package main;
public class AsphaltCar extends RallyCar {
    private double downforce;

    public AsphaltCar(String make, String model, int horsepower, double downforce) {
        super(make, model, horsepower);
        this.downforce = downforce;
    }

    public double getDownforce() {
        return this.downforce;
    }

    //returns performance based on a specific algorithm
    @Override
    public double calculatePerformance() {
        return Horsepower() * Math.round(Math.pow(getDownforce(), 0.5) * 100.0) / 100.0;
    }
}
