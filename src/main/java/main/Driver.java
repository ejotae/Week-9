package main;

public class Driver {
    private String name;
    private String country;
    private int points;
    private RallyCar car; //Dependency Inversion Principle: depends on abstraction

    public Driver(String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.points = 0;
        this.car = car;
    }

    public String getName() {
        return this.name;
    }

    public void setCar(RallyCar car) {
        this.car = car;
    }

    public int getPoints() {
        return this.points;
    }

    public RallyCar getCar() {
        return this.car;
    }

    public String getCountry() {
        return country;
    }

    public void addPoints(int points) {
        this.points += points;
    }
}
