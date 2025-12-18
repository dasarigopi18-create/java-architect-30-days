package Inheritance;

public class Bird {
    public void fly() {
        System.out.println("This will Fly");
    }

    public static void main(String[] args) {
        Penguin venus = new Penguin();
        venus.fly();
    }
}

class Duck extends Bird {
    public void quack() {
        System.out.println("Quack");
    }
}

class Penguin extends Bird {
    public void swim() {
        System.out.println("Swim");
    }
}
