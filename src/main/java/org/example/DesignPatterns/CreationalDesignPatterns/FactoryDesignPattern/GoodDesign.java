package org.example.DesignPatterns.CreationalDesignPatterns.FactoryDesignPattern;

public class GoodDesign {
    static void main() {
        System.out.println("CAR=========");
        Vehicle vehicle = VehicleFactory.createVehicle("Car");
        vehicle.start();vehicle.stop();

        System.out.println("BIKE=========");
        Vehicle vehicle2 = VehicleFactory.createVehicle("Bike");
        vehicle2.start();vehicle2.stop();

        System.out.println("BICYCLE=========");
        Vehicle vehicle3 = VehicleFactory.createVehicle("Bicycle");
        vehicle3.start();vehicle3.stop();
    }
}

class VehicleFactory {
    public static Vehicle createVehicle(String type){
        if(type.equals("Bike")){
            return new Bike();
        } else if (type.equals("Car")) {
            return new Car();
        } else if (type.equals("Bicycle")) {
            return new Bicycle();
        }else{
            throw new IllegalArgumentException("Invalid Vehicle type");
        }
    }
}
