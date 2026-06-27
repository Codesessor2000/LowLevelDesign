package org.example.DesignPatterns.StructuralDesignPatterns.DecoratorDesignPattern;

public class DecoratorDesign {
    static void main() {
        Coffee c1 = new Expresso();
        Coffee c2 = new Cuppachino();

        System.out.println(c1.getDescription() + " " + c2.getCost());
        System.out.println(c2.getDescription() + " " + c1.getCost());
        Coffee c3 = new CremeDecorator(c1);
        System.out.println(c3.getDescription() + " " + c3.getCost());
        Coffee c4 = new HazelnutDecorator(c2);
        System.out.println(c4.getDescription() + " " + c4.getCost());

        Coffee c5 = new HazelnutDecorator(c3);
        System.out.println(c5.getDescription() + " " + c5.getCost());

        Coffee c6 = new CremeDecorator(c4);
        System.out.println(c6.getDescription() + " " + c6.getCost());
    }
}

interface Coffee{
    String getDescription();
    double getCost();
}
class Expresso implements Coffee{
    @Override
    public String getDescription() {
        return "Expresso";
    }
    @Override
    public double getCost() {
        return 1.0;
    }
}
class Cuppachino implements Coffee{
    @Override
    public String getDescription() {
        return "Cuppachino";
    }
    @Override
    public double getCost() {
        return 2.0;
    }
}

class CoffeeDecorator implements Coffee{
    Coffee coffee;
    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
    @Override
    public String getDescription() {
        return coffee.getDescription();
    }
    @Override
    public double getCost() {
        return coffee.getCost();
    }
}

class CremeDecorator extends CoffeeDecorator{
    public CremeDecorator(Coffee coffee) {
        super(coffee);
    }
    @Override
    public String getDescription() {
        return coffee.getDescription()+ "+Milk";
    }
    @Override
    public double getCost() {
        return coffee.getCost()+ 0.5;
    }
}

class HazelnutDecorator extends CoffeeDecorator{
    public HazelnutDecorator(Coffee coffee) {
        super(coffee);
    }
    @Override
    public String getDescription() {
        return coffee.getDescription()+"+Hazelnut";
    }
    @Override
    public double getCost() {
        return coffee.getCost()+0.75;
    }
}