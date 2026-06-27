package org.example.DesignPatterns.BehaviouralDesignPatterns.StateDesignPattern;

public class TrafficLightOld {
    static void main() {
        TrafficLight tl = new TrafficLight();
        tl.next();
        tl.next();
        tl.next();

        tl.setColor("BLINKING");
        tl.next();
        tl.next();
        tl.next();
    }
}

class TrafficLight{
    private String color;
    public TrafficLight(){
        this.color = "RED";
    }

    public void next(){
        if(color.equals("RED")){
            color = "GREEN";
            System.out.println("Light has changed from RED to GREEN");
        } else if(color.equals("GREEN")){
            color = "YELLOW";
            System.out.println("Light has changed from GREEN to YELLOW");
        } else if (color.equals("YELLOW")){
            color = "RED";
            System.out.println("Light has changed from YELLOW to RED");
        } else if(color.equals("BLINKING")){
            color = "MAINTENANCE";
            System.out.println("Switching to maintenance mode....");
        } else if(color.equals("MAINTENANCE")){
            color = "RED";
            System.out.println("Maintenance done...switching to RED");
        }
    }

    public String getColor(){
        return color;
    }
    public void setColor(String color){
        this.color = color;
    }
}
