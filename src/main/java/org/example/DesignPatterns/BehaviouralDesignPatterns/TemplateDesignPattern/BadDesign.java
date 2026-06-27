package org.example.DesignPatterns.BehaviouralDesignPatterns.TemplateDesignPattern;

public class BadDesign {
    static void main() {
        Tea t = new Tea();
        System.out.println("==================");
        Coffee c = new Coffee();
    }
}

class Tea{
    public Tea(){
        prepare();
    }
    public void prepare(){
        System.out.println("preparing Tea");
        boilWater();
        dipBag();
        addSugar();
        pourInCup();
        System.out.println("Tea Ready!");
    }
    public void boilWater(){
        System.out.println("boil water...");    //default step
    }
    public void dipBag(){
        System.out.println("Dipping Tea Bag...");   //step variation
    }
    public void addSugar(){
        System.out.println("adding sugar...");  //default step
    }
    public void pourInCup(){
        System.out.println("pour in a cup..."); //step variation
    }
}

class Coffee{
    public Coffee(){
        prepare();
    }
    public void prepare(){
        System.out.println("preparing Coffee");
        boilWater();
        dipCoffeeBag();
        addSugar();
        pourInCup();
        System.out.println("Coffee Ready!");
    }
    public void boilWater(){
        System.out.println("boil water...");
    }
    public void dipCoffeeBag(){
        System.out.println("Dipping TeaBag...");
    }
    public void addSugar(){
        System.out.println("adding sugar...");
    }
    public void pourInCup(){
        System.out.println("pour in a closed cup...");
    }
}
