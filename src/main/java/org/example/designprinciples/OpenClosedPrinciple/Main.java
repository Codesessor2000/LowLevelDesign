package org.example.designprinciples.OpenClosedPrinciple;

public class Main{
    static void main() {
        Circle circle = new Circle();
        Rectangle rectangle = new Rectangle();
        Square square = new Square();
        Triangle triangle = new Triangle();
        circle.calculateArea();
        rectangle.calculateArea();
        square.calculateArea();
        triangle.calculateArea();
    }
}
