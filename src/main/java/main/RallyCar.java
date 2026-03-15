package main;
public abstract class RallyCar {
    private String make;
    private String model;
    private int horsepower;

    public RallyCar(String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    public String getMake() {
        return this.make;
    }

    public String getModel() {
        return this.model;
    }

    public int Horsepower() {
        return this.horsepower;
    }
    
    //abstract method for each subclass to implement
    public abstract double calculatePerformance();
}
