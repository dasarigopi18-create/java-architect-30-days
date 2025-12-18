package OOPS;

public class Vehicle {

    String brand;
    String model;
    int year;
    private double mileage;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = 0.0;
    }

    public void startEngine() {
        System.out.println("The Engine Starts " + brand );
    }

    public void drive(double miles) {
        this.mileage += miles;
        System.out.println("Drove " + miles + " miles.");
    }

    public double getMileage() {
        return this.mileage;

    }
}
