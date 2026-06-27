package org.example.DesignPatterns.StructuralDesignPatterns.FacadeDesignPatterg;

public class FacadeDesign {
    static void main() {
        System.out.println("FacadeDesign");
        Tea t = new Tea();
        System.out.println(t);
    }
}
class Tea{
    public Tea(){
        prepareTea();
    }
    void prepareTea(){
        boilWater();
        addTeaBag();
        addSugar();
        brew();
        pour();
    }
    void boilWater(){
        System.out.println("boil water");
    }
    void addSugar(){
        System.out.println("add sugar");
    }
    void brew(){
        System.out.println("brew");
    }
    void pour(){
        System.out.println("pour");
    }
    void addTeaBag(){
        System.out.println("add tea bag");
    }
}
