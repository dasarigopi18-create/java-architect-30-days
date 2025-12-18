package Inheritance.composition;

public class Car{
    private String model;
    private Engine engine;

    public Car(String model, String engineType) {
        this.model = model;
        this.engine = new Engine(engineType);
    }

    public void start() {
        engine.start();
        System.out.println(model + " is running");
    }

    public void changeEngineType(String newType) {
        this.engine = new Engine(newType);
    }
    
}
