package org.example.OOPS.demopackage;

public class PolyDemo {
    static void main() {
        Vehicle vehicle = new Vehicle();
        vehicle.start();

        vehicle = new Bike();
        vehicle.start();

        vehicle = new Car();
        vehicle.start();

    }
}

class Vehicle{
    void start(){
        System.out.println("I am a Vehicle instance");
    }
}
class Bike extends Vehicle{
    @Override
    public void start(){
        System.out.println("I am a Bike instance");
    }
}
class Car extends Vehicle{
    @Override
    public void start(){
        System.out.println("I am a Car instance");
    }
}