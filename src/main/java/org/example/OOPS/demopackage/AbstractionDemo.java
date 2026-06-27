package org.example.OOPS.demopackage;

public class AbstractionDemo {
    static void main() {
//        Bear b = new Bear();
//        b.eat();b.legs();b.play();
        Fan f = new Fan();
        f.doSomething();
    }
}
abstract class Animal implements Pet{
    public void eat(){
        System.out.println("Animal is eating");
    }
    abstract void legs();

    @Override
    public void play() {
        System.out.println("Animal is playing");
    }
}
class Bear extends Animal{
    public void eat(){
        System.out.println("Bear is eating");
    }
    void legs(){
        System.out.println("Bear has 4 legs");
    }
    @Override
    public void play() {
        System.out.println("Bear is playing");
    }
}
interface Pet{
    void play();
}

interface ElectronicItem{
    default void doSomething(){
        System.out.println("Conducts electricity");
    }
}
class Motor{
    public void doSomething(){
        System.out.println("Motor is running");
    }
}
class Fan extends Motor implements ElectronicItem{
    public void doSomething(){
        System.out.println("Fan is running");
    }
}