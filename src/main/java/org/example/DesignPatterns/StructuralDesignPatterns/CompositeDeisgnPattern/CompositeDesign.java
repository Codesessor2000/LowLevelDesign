package org.example.DesignPatterns.StructuralDesignPatterns.CompositeDeisgnPattern;

import java.util.ArrayList;
import java.util.List;

public class CompositeDesign {
    static void main() {
        SmartComponent ac = new AirConditioner();
        SmartComponent light = new SmartLight();

        CompositeSmartComponent room1 = new CompositeSmartComponent();
        room1.add(ac);
        room1.add(light);
        CompositeSmartComponent room2 = new CompositeSmartComponent();
        room2.add(new AirConditioner());
        room2.add(new SmartLight());

        CompositeSmartComponent floor1 = new CompositeSmartComponent();
        floor1.add(room1);
        floor1.add(room2);

        CompositeSmartComponent house = new CompositeSmartComponent();
        house.add(floor1);

        System.out.println("Turning ON all he devices in the house");
        house.turnOn();house.turnOff();

        System.out.println("Turning ON all he devices in the floor");
        floor1.turnOn();floor1.turnOff();

        System.out.println("Turning ON all he devices in the room");
        room1.turnOn();room1.turnOff();

        System.out.println("Turning ON AC in room 1");
        ac.turnOn();ac.turnOff();
    }
}

interface SmartComponent{
    void turnOn();
    void turnOff();
}

class AirConditioner implements SmartComponent{

    @Override
    public void turnOn() {
        System.out.println("Air conditioner turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("Air conditioner turned off");
    }
}

class SmartLight implements SmartComponent{

    @Override
    public void turnOn() {
        System.out.println("Light turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("Light turned off");
    }
}

class CompositeSmartComponent implements SmartComponent{
    List<SmartComponent> components = new ArrayList<>();
    @Override
    public void turnOn() {
        for (SmartComponent component : components) {
            component.turnOn();
        }
    }

    @Override
    public void turnOff() {
        for (SmartComponent component : components) {
            component.turnOff();
        }
    }

    void add(SmartComponent component){
        components.add(component);
    }
    void remove(SmartComponent component){
        components.remove(component);
    }
}
