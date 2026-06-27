package org.example.DesignPatterns.CreationalDesignPatterns.AbstractFactoryDesignPattern;

import org.example.DesignPatterns.CreationalDesignPatterns.FactoryDesignPattern.Bicycle;
import org.example.DesignPatterns.CreationalDesignPatterns.FactoryDesignPattern.Bike;
import org.example.DesignPatterns.CreationalDesignPatterns.FactoryDesignPattern.Car;
import org.example.DesignPatterns.CreationalDesignPatterns.FactoryDesignPattern.Vehicle;

public class GoodDesign {
    static void main() {

        System.out.println("==================");
        System.out.println("BICYCLE FACTORY");
        VehicleFactory vf = new BicycleFactory();
        Vehicle bicycle = vf.createVehicle();
        bicycle.start();bicycle.stop();
        System.out.println("==================");
        System.out.println("CAR FACTORY");
        VehicleFactory vf2 = new CarFactory();
        Vehicle car = vf2.createVehicle();
        car.start();car.stop();
        System.out.println("==================");

        System.out.println("BIKE FACTORY");
        VehicleFactory vf3 = new BikeFactory();
        Vehicle bike = vf3.createVehicle();
        bike.start();bike.stop();
        System.out.println("==================");
    }
}

interface VehicleFactory{
    Vehicle createVehicle();
}

class CarFactory implements VehicleFactory{
    @Override
    public Vehicle createVehicle(){
        return new Car();
    }
}
class BikeFactory implements VehicleFactory{
    @Override
    public Vehicle createVehicle(){
        return new Bike();
    }
}
class BicycleFactory implements VehicleFactory{
    @Override
    public Vehicle createVehicle(){
        return new Bicycle();
    }
}
