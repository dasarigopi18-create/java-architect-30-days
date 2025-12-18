package Inheritance.composition;

public class Engine {

    private String type;

    public String getType() {
        return type;
    }

    public Engine(String type){
        this.type = type;
    }
    public void start() {
        System.out.println("Starting " + type + " Engine");
    }
}

