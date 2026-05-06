package BehavioralPattern.stateDesignPattern.VendingMachine.state.impl;

import BehavioralPattern.stateDesignPattern.VendingMachine.context.Item;
import BehavioralPattern.stateDesignPattern.VendingMachine.context.ItemShelf;
import BehavioralPattern.stateDesignPattern.VendingMachine.context.VendingMachine;
import BehavioralPattern.stateDesignPattern.VendingMachine.state.VendingMachineState;

public class DispenseState implements VendingMachineState {
    DispenseState(VendingMachine machine,int codeNumber) throws Exception {
        System.out.println("State changed to: DispenseState");
        dispenseProduct(machine, codeNumber);
    }

    @Override
    public Item dispenseProduct(VendingMachine machine, int codeNumber) throws Exception {
        for (ItemShelf item : machine.getInventory().getItemShelves()) {
            if(item.getCode() == codeNumber){
                System.out.println("Dispensing product: " + item.getCode());
                machine.setState(new IdleState());
                return item.getItem();
            }
        }
        machine.setState(new IdleState());
        return null;
    }
}
