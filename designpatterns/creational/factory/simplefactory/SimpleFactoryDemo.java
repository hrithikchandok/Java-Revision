package designpatterns.creational.factory.simplefactory;

/*
 * Simple Factory (a.k.a. Static Factory) — NOT a GoF pattern, but the
 * starting point everyone writes first.
 *
 * One factory class owns a big if/else that news up the right product.
 * Drawback: every new product type forces you to EDIT createVehicle(),
 * which violates the Open/Closed Principle. The Factory Method pattern
 * fixes this — see ../factorymethod.
 *
 * Run: java SimpleFactoryDemo.java
 */

interface Vehicle {
    void drive();
}

class Car implements Vehicle {
    public void drive() { System.out.println("Driving a Car"); }
}

class Truck implements Vehicle {
    public void drive() { System.out.println("Driving a Truck"); }
}

class VehicleFactory {
    public Vehicle createVehicle(String type) {
        if (type.equalsIgnoreCase("CAR")) {
            return new Car();
        } else if (type.equalsIgnoreCase("TRUCK")) {
            return new Truck();
        }
        // Adding a new vehicle means touching this method -> breaks OCP.
        throw new IllegalArgumentException("Unknown vehicle type: " + type);
    }
}

public class SimpleFactoryDemo {
    public static void main(String[] args) {
        VehicleFactory factory = new VehicleFactory();
        Vehicle myVehicle = factory.createVehicle("CAR");
        myVehicle.drive();
    }
}
