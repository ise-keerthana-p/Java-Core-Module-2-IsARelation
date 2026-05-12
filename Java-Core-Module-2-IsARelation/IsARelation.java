/*
 * IS-A Relationship in Java:
 * IS-A relationship is achieved using inheritance.
 *
 * Example:
 * Car IS-A Vehicle
 * Dog IS-A Animal
 */

// Parent class
class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

// Child class
class Car extends Vehicle {

    void drive() {
        System.out.println("Car is moving");
    }
}

public class IsARelation {
    public static void main(String[] args) {

        // Creating object of child class
        Car obj = new Car();

        // Accessing parent class method
        obj.start();

        // Accessing child class method
        obj.drive();
    }
}