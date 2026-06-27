package org.example.OOPS.demopackage;

public class EncapsulationDemo {
    static void main() {

    }
}
class MyCar{
    private int tyres;
    private String name;

    public void setTyres(int tyres) {
        this.tyres = tyres;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getTyres() {
        return tyres;
    }
    public String getName() {
        return name;
    }
}
