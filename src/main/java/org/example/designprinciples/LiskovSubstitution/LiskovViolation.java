package org.example.designprinciples.LiskovSubstitution;

public class LiskovViolation {
    static void main() throws Exception {
        Vehicle vehicle = new Vehicle();
        vehicle.startEngine();

        Car car = new Car();
        car.startEngine();

        try {
            Bicycle bicycle = new Bicycle();
            bicycle.startEngine();
        }catch (Exception e){
            System.out.println("Exception caught:::"+ e);
        }


    }
}

class Vehicle{
    public void startEngine() throws Exception {
        System.out.println("starting vehicle engine");
    }
}
class Car extends Vehicle{
    public void startEngine(){
        System.out.println("starting car engine");
    }
}
class Bike extends Vehicle{
    public void startEngine(){
        System.out.println("starting bike engine");
    }
}
class Bicycle extends Vehicle{
    public void startEngine() throws Exception {
        throw new Exception("Bicycle doesnot have engine");
    }
}
class Cart extends Vehicle{
    public void startEngine() throws Exception {
        throw new Exception("Cart doesnot have an engine");
    }
}
