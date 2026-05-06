package BehavioralPattern.commandDesignPattern.Remote;

import BehavioralPattern.commandDesignPattern.Remote.command.Command;
import BehavioralPattern.commandDesignPattern.Remote.command.FanCommand;
import BehavioralPattern.commandDesignPattern.Remote.command.LightCommand;
import BehavioralPattern.commandDesignPattern.Remote.context.Fan;
import BehavioralPattern.commandDesignPattern.Remote.context.Light;

public class RemoteDemo {
    public static void main(String[] args) {
        RemoteControl remoteControl = getRemoteControl();

        remoteControl.onButtonClick(0); // Living Room Light is ON
        remoteControl.onButtonClick(0); // Living Room Light is OFF
        remoteControl.onButtonClick(1); // Kitchen Light is ON
        remoteControl.onButtonClick(1); // Kitchen Light is OFF
        remoteControl.onButtonClick(2); // Kitchen Light is OFF
        remoteControl.onButtonClick(2); // Kitchen Light is OFF
    }

    private static RemoteControl getRemoteControl() {
        RemoteControl remoteControl = new RemoteControl();

        Light livingRoomLight = new Light("Living Room");
        Light kitchenLight = new Light("Kitchen");
        Fan fan = new Fan();

        Command livingRoom = new LightCommand(livingRoomLight);
        Command kitchen = new LightCommand(kitchenLight);
        Command normalFan = new FanCommand(fan);

        remoteControl.setCommand(0, livingRoom);
        remoteControl.setCommand(1, kitchen);
        remoteControl.setCommand(2, normalFan);
        return remoteControl;
    }
}
