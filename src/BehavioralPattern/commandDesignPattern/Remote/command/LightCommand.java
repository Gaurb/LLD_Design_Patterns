package BehavioralPattern.commandDesignPattern.Remote.command;

import BehavioralPattern.commandDesignPattern.Remote.context.Light;

public class LightCommand implements Command {
    private Light light;

    public LightCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.on();
    }

    @Override
    public void undo() {
        light.off();
    }
}
