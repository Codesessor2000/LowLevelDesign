package org.example.DesignPatterns.StructuralDesignPatterns.BridgeDesignPattern;

public class BridgeDesign {
    static void main() {
        Shape redCircle = new Circle(new Red());
        Shape greenRectangle = new Rectangle(new Green());
        Shape blueTriangle = new Triangle(new Blue());

        redCircle.draw();
        greenRectangle.draw();
        blueTriangle.draw();
    }
}
interface Color{
    String fill();
}
class Red implements Color{
    @Override
    public String fill() {
        return "Red";
    }
}
class Green implements Color{
    @Override
    public String fill() {
        return "Green";
    }
}
class Blue implements Color{
    @Override
    public String fill() {
        return "Blue";
    }
}

abstract class Shape{
    protected Color color;
    public Shape(Color color){
        this.color = color;
    }
    abstract void draw();
}

class Circle extends Shape{
    public Circle(Color color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.println("Circle in "+ color.fill());
    }
}
class Rectangle extends Shape{
    public Rectangle(Color color) {
        super(color);
    }
    @Override
    public void draw() {
        System.out.println("Rectangle in "+ color.fill());
    }
}
class Triangle extends Shape{
    public Triangle(Color color) {
        super(color);
    }
    @Override
    public void draw() {
        System.out.println("Triangle in "+ color.fill());
    }
}