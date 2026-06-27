package org.example.OOPS.demopackage;

public class DiamondProblem {
    public static void main(String[] args){
        Aeroplane a = new Aeroplane();
        a.start();

    }
}

interface MyVehicle {
    abstract void start();
}
interface MyPlane{
    abstract void start();
}
class Aeroplane implements MyVehicle, MyPlane {
    @Override
    public void start(){
        System.out.println("I am a Aeroplane instance");
    }
}
