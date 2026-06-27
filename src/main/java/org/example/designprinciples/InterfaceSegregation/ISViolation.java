package org.example.designprinciples.InterfaceSegregation;

public class ISViolation {
    static void main() {
        Car car = new Car();
        car.doors();car.legs();car.seats();

        Horse horse = new Horse();
        horse.doors();horse.seats();horse.legs();
    }
}
interface BadVehicle {
    void legs();
    void doors();
    void seats();
}

class Car implements BadVehicle {
    @Override
    public void legs() {
        throw new  UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void doors() {
        System.out.println("Car has 4 doors");
    }

    @Override
    public void seats() {
        System.out.println("Car has 6 seats");
    }
}

class Horse implements BadVehicle {
    @Override
    public void legs() {
        System.out.println("Horse has 4 legs");
    }

    @Override
    public void doors() {
        throw new  UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void seats() {
        System.out.println("Horse has 1 seat");
    }
}
