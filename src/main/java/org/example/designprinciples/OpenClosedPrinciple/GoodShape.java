package org.example.designprinciples.OpenClosedPrinciple;

public interface GoodShape {
    public void calculateArea();
}

class Circle implements GoodShape {
    @Override
    public void calculateArea() {
        System.out.println("calculating area of circle");
    }
}
class Rectangle implements GoodShape {
    @Override
    public void calculateArea() {
        System.out.println("calculating area of rectangle");
    }
}
class Square implements GoodShape {
    @Override
    public void calculateArea() {
        System.out.println("calculating area of square");
    }
}
class Triangle implements GoodShape {
    private int base;
    private int height;

    @Override
    public void calculateArea() {
        System.out.println("calculating area of triangle: "+ 0.5*base*height);
    }
}
