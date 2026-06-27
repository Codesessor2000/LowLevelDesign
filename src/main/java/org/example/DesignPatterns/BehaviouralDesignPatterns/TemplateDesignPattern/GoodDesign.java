package org.example.DesignPatterns.BehaviouralDesignPatterns.TemplateDesignPattern;

public class GoodDesign {
    static void main() {
        Beverage tea = new TeaBeverage();
        tea.prepareRecipe();
        System.out.println("=================");
        Beverage coffee = new CoffeeBeverage();
        coffee.prepareRecipe();
    }
}

abstract class Beverage{
    final void prepareRecipe(){
        boilWater();
        addSugar();
        dipBag();
        pourInCup();
    }

    void boilWater(){
        System.out.println("boiling water...");
    }
    void addSugar(){
        System.out.println("adding sugar...");
    }
    abstract void dipBag();
    abstract void pourInCup();
}

class TeaBeverage extends Beverage{

    @Override
    void dipBag() {
        System.out.println("dipping Tea Bag");
    }

    @Override
    void pourInCup() {
        System.out.println("pouring in a Cup");
    }
}

class CoffeeBeverage extends Beverage{
    @Override
    void dipBag(){
        System.out.println("dipping Coffee Bag");
    }
    @Override
    void pourInCup(){
        System.out.println("pouring in a closed Cup");
    }
}

