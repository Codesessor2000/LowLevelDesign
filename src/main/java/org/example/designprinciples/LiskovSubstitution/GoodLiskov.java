package org.example.designprinciples.LiskovSubstitution;

public class GoodLiskov {
    static void main() {
        GoodCar car = new GoodCar();
        car.move();car.startEngine();
        System.out.println("===========================");

        GoodBicycle bicycle = new GoodBicycle();
        bicycle.move();bicycle.startEngine();
    }
}

abstract class GoodVehicle{
    void move(){
        System.out.println("moving vehicle");
    }
}

abstract class EngineVehicle extends GoodVehicle{
    void move(){
        System.out.println("moving engine vehicle");
    }
    void startEngine(){
        System.out.println("starting engine vehicle");
    }
}

abstract class NonEngineVehicle extends EngineVehicle{
    void move(){
        System.out.println("moving non engine vehicle");
    }
}

class GoodCar extends EngineVehicle{
    void move(){
        System.out.println("moving car");
    }
    @Override
    void startEngine() {
        System.out.println("starting Car engine");
    }
}

class GoodBicycle extends NonEngineVehicle{
    void move(){
        System.out.println("moving bicycle");
    }
}
