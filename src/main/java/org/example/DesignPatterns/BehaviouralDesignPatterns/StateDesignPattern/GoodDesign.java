package org.example.DesignPatterns.BehaviouralDesignPatterns.StateDesignPattern;

public class GoodDesign {
    static void main() {
        TrafficLightContext c = new TrafficLightContext();
        c.next();
        c.next();
        c.next();
        c.next();
    }
}

interface TrafficLightState{
    void next(TrafficLightContext context);
    String getColor();
}
class RedState implements TrafficLightState{
    @Override
    public void next(TrafficLightContext context){
        System.out.println("Switching from RED to GREEN");
        context.setState(new GreenState());
    }

    @Override
    public String getColor(){
        return "RED";
    }
}

class GreenState implements TrafficLightState{
    @Override
    public void next(TrafficLightContext context){
        System.out.println("Switching from GREEN to YELLOW");
        context.setState(new YellowState());
    }
    @Override
    public String getColor(){
        return "GREEN";
    }
}

class YellowState implements TrafficLightState{
    @Override
    public void next(TrafficLightContext context){
        System.out.println("Switching from YELLOW to RED");
        context.setState(new RedState());
    }
    @Override
    public String getColor(){
        return "YELLOW";
    }
}

class TrafficLightContext{
    private TrafficLightState state;

    public TrafficLightContext(){
        state = new RedState();
    }
    public void setState(TrafficLightState state){
        this.state = state;
    }
    public void next(){
        state.next(this);
    }
    public String getColor(){
        return state.getColor();
    }

}
