package org.example.DesignPatterns.CreationalDesignPatterns.FactoryDesignPattern;

public class BadDesign {
    static void main() {

        /*System.out.println("For car");
        Vehicle v = new Car();
        v.start();v.stop();

        System.out.println("For bike");
        Vehicle v2 = new Bike();
        v2.start();v2.stop();

        System.out.println("For bicycle");
        Vehicle v3 = new Bicycle();
        v3.start();v3.stop();*/

        String vehicleType = "Car";

        Vehicle vehicle;

        if(vehicleType.equals("Bike")){
            vehicle = new Bike();
        }else if(vehicleType.equals("Car")){
            vehicle = new Car();
        }else if(vehicleType.equals("Bicycle")){
            vehicle = new Bicycle();
        }else{
            throw new RuntimeException("Invalid Vehicle Type");
        }
        vehicle.start();
        vehicle.stop();
    }
}

