package org.example.designprinciples.OpenClosedPrinciple;

public class BadShape {
    private String type;

    public void calculateArea(){
        if(type.equals("circle")){
            System.out.println("calculating area of circle");
        }else if(type.equals("rectangle")){
            System.out.println("calculating area of rectangle");
        }else if(type.equals("square")){
            System.out.println("calculating area of square");
        }
    }
}
