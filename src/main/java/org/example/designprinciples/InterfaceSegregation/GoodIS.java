package org.example.designprinciples.InterfaceSegregation;

public class GoodIS {
    static void main() {
        System.out.println("====car====");
        GoodHorse goodHorse = new GoodHorse();
        goodHorse.legs();goodHorse.seats();
        System.out.println("===Horse===");
        GoodCar car = new GoodCar();
        car.doors();car.seats();
    }
}
interface Door{
    void doors();
}
interface Seat{
    void seats();
}
interface Legs{
    void legs();
}

class GoodHorse implements Seat, Legs{
    @Override
    public void seats() {
        System.out.println("1 seat");
    }
    @Override
    public void legs() {
        System.out.println("4 legs");
    }
}

class GoodCar implements Door, Seat{
    @Override
    public void doors() {
        System.out.println("4 doors");
    }
    @Override
    public void seats() {
        System.out.println("6 seats");
    }
}