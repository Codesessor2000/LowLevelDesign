package org.example.DesignPatterns.BehaviouralDesignPatterns.CommandDesignPattern;

public class WithCommandDesign {
    static void main() {
        TV tv = new TV();
        Command turnOn = new TurnOnCommand(tv);
        Command turnOff = new TurnOffCommand(tv);
        Command specialCommand = new TurnOnTVandSetChannelandVolume(tv, 20, 60);

        Command changeChannelCommand = new ChangeChannelCommand(tv, 200);

        RemoteControl rc = new RemoteControl();
        rc.setOnCommand(turnOn);
        rc.setSpecialCommand(specialCommand);
        rc.setOffCommand(turnOff);

        rc.pressOnButton();
        rc.pressSpecialCommand();
        rc.pressOffCommand();

        changeChannelCommand.execute();

    }
}
interface Command{
    void execute();
}

class TurnOnCommand implements Command{
    private TV tv;

    public TurnOnCommand(TV tv){
        this.tv = tv;
    }
    @Override
    public void execute(){
        tv.turnOn();
    }
}

class TurnOffCommand implements Command{
    private TV tv;
    public TurnOffCommand(TV tv){
        this.tv = tv;
    }

    @Override
    public void execute(){
        tv.turnOff();
    }
}

class TurnOnTVandSetChannelandVolume implements Command{
    private TV tv;
    private int channel;
    private int volume;
    public TurnOnTVandSetChannelandVolume(TV tv, int channel, int volume) {
        this.tv = tv;
        this.channel = channel;
        this.volume = volume;
    }

    @Override
    public void execute(){
        tv.turnOn();
        tv.changeChannel(channel);
        tv.changeVolume(volume);
    }
}

class ChangeChannelCommand implements Command{
    private TV tv;
    private int channel;

    public ChangeChannelCommand(TV tv, int channel){
        this.tv = tv;
        this.channel = channel;
    }

    @Override
    public void execute(){
        tv.turnOn();
        tv.changeChannel(channel);
    }
}

class RemoteControl{
    private Command onCommand;
    private Command offCommand;
    private Command specialCommand;

    public void setOnCommand(Command onCommand){
        this.onCommand = onCommand;
    }
    public void setOffCommand(Command offCommand){
        this.offCommand = offCommand;
    }
    public void setSpecialCommand(Command specialCommand){
        this.specialCommand = specialCommand;
    }

    public void pressOnButton(){
        onCommand.execute();
    }
    public void pressOffCommand(){
        offCommand.execute();
    }
    public void pressSpecialCommand(){
        specialCommand.execute();
    }
}


