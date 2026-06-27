package org.example.DesignPatterns.BehaviouralDesignPatterns.CommandDesignPattern;

public class WithoutCommandDesign {
    static void main() {

    }
}
class TV {
    public void turnOn(){
        System.out.println("TV turned on");
    }
    public void turnOff(){
        System.out.println("TV turned off");
    }
    public void changeChannel(int channel){
        System.out.println("TV changed channel: " + channel);
    }
    public void changeVolume(int volume){
        System.out.println("TV changed volume: " + volume);
    }
}

class Remote{
    TV tv;
    public Remote(TV tv){
        this.tv = tv;
    }
    public void pressOnButton(){
        System.out.println("Remote pressed ON button");
        tv.turnOn();
    }
    public void pressOffButton(){
        System.out.println("Remote pressed OFF button");
        tv.turnOff();
    }
    public void changeVolume(int volume){
        System.out.println("Remote changed volume: " + volume);
        tv.changeVolume(volume);
    }
    public void changeChannel(int channel){
        System.out.println("Remote changed channel: " + channel);
        tv.changeChannel(channel);
    }
    public void pressVolumeButton(int volume){
        System.out.println("Remove changed volume: " + volume);
        tv.changeVolume(volume);
    }

    public void pressOnChangeVolumeAndChannel(int volume, int channel){
        tv.turnOn();
        tv.changeVolume(volume);
        tv.changeChannel(channel);
    }
}