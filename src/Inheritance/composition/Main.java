package Inheritance.composition;

public class Main {

    public static void main(String[] args) {
        Car volvo = new Car("XC90", "Automatic");

        volvo.start();
        volvo.changeEngineType("Electric");
        volvo.start();
    }
}
