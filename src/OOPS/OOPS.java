package OOPS;

public class OOPS {
    /*
    Encapsulation: This principle involves wrapping the data (variables) and code/methods acting on the data into a single unit (a class).
    It restricts direct access to some of an object's components, typically using access modifiers (like private), and only allows interaction through public methods (getters and setters),
    thereby protecting the integrity of the data.
    Inheritance: This allows a new class (subclass or derived class) to inherit properties and behaviors (fields and methods) from an existing class (superclass or parent class).
    This promotes code reusability and establishes a natural "is-a" relationship between classes (e.g., a Car is a Vehicle). It is implemented using the extends keyword in Java.
    Polymorphism: Meaning "many forms," polymorphism allows an object to take on many forms or for a single method to have different implementations. In Java, this is achieved through method overloading (compile-time polymorphism) and
    method overriding (run-time polymorphism).
    Abstraction: This concept involves hiding complex implementation details and showing only the necessary features of an object.
    It is used to manage complexity by providing a simplified, high-level view. Abstraction in Java is achieved using abstract classes and interfaces.
     */



    public static void main(String[] args) {
        Vehicle jeep = new Vehicle("JEEP", "GEN-X", 1992);
        jeep.startEngine();
        jeep.drive(35.0);
        jeep.getMileage();
        Mercedez GLC = new Mercedez("MERCEDEZ", "GLC", 2025, true);
        GLC.openSunroof();
    }
}
