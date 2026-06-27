package org.example.DesignPatterns.StructuralDesignPatterns.AdapterDesignPattern;

public class AdapterDesign {
    static void main() {
        ACAdapter ac = new ACAdapter(new AirConditioner());
        TVAdapter tv = new TVAdapter(new TV());
        ac.turnOn();tv.turnOn();
        System.out.println("==========================================");
        ac.turnOff();tv.turnOff();
    }
}

interface SmartDevice{
    void turnOn();
    void turnOff();
}

class AirConditioner {
    void connectWithBluetooth(){
        System.out.println("AirConditioner Connected with Bluetooth");
    }
    void startCooling(){
        System.out.println("AirConditioner started cooling");
    }
    void stopCooling(){
        System.out.println("AirConditioner stopped cooling");
    }
    void disconnectBluetooth(){
        System.out.println("AirConditioner disconnected with Bluetooth");
    }
}

class TV{
    void connectWithWifi(){
        System.out.println("TV Connected with Wifi");
    }
    void startShow(){
        System.out.println("TV starting show");
    }
    void stopShow(){
        System.out.println("TV stopping show");
    }
    void disconnectWithWifi(){
        System.out.println("TV disconnected with Wifi");
    }
}

class ACAdapter implements SmartDevice{
    AirConditioner airConditioner;
    public ACAdapter(AirConditioner airConditioner){
        this.airConditioner = airConditioner;
    }
    @Override
    public void turnOn() {
        airConditioner.connectWithBluetooth();
        airConditioner.startCooling();
    }

    @Override
    public void turnOff() {
        airConditioner.stopCooling();
        airConditioner.disconnectBluetooth();
    }
}

class TVAdapter implements SmartDevice{
    TV tv;
    public TVAdapter(TV tv){
        this.tv = tv;
    }

    @Override
    public void turnOn() {
        tv.connectWithWifi();
        tv.startShow();
    }

    @Override
    public void turnOff() {
        tv.stopShow();
        tv.disconnectWithWifi();
    }
}
