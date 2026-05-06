package BehavioralPattern.commandDesignPattern.Remote;

import BehavioralPattern.commandDesignPattern.Remote.command.Command;

public class RemoteControl {
    Command[] commands;
    boolean[] isOn;

    public RemoteControl() {
        commands = new Command[5];
        isOn = new boolean[5];
        for (int i = 0; i < 5; i++) {
            commands[i] = null;
            isOn[i] = false;
        }
    }

    public RemoteControl(int capacity) {
        commands = new Command[capacity];
        isOn = new boolean[capacity];
        for (int i = 0; i < capacity; i++) {
            commands[i] = null;
            isOn[i] = false;
        }
    }

    public void setCommand(int slot, Command command) {
        commands[slot] = command;
    }

    public void onButtonClick(int slot) {
        int n = commands.length;
        if (slot < n && commands[slot] != null) {
            if (isOn[slot]) {
                System.out.println("Turning off the device in slot " + slot);
                commands[slot].undo();
                isOn[slot] = false;
            } else {
                System.out.println("Turning on the device in slot " + slot);
                commands[slot].execute();
                isOn[slot] = true;
            }
        } else if (slot < n) {
            System.out.println("No command assigned to this slot");
        } else {
            System.out.println("Invalid slot number");
        }
    }

}
