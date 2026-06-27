package org.example.DesignPatterns.CreationalDesignPatterns.FactoryDesignPattern;

public class Bicycle implements Vehicle{
    @Override
    public void start() {
        System.out.println("Bicycle start");
    }
    @Override
    public void stop() {
        System.out.println("Bicycle stop");
    }
}
