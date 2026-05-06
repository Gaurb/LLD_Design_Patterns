package BehavioralPattern.stateDesignPattern.VendingMachine.state.impl;

import BehavioralPattern.stateDesignPattern.VendingMachine.context.ItemShelf;
import BehavioralPattern.stateDesignPattern.VendingMachine.context.VendingMachine;
import BehavioralPattern.stateDesignPattern.VendingMachine.state.VendingMachineState;

public class SelectionState implements VendingMachineState {
    public SelectionState() {
        System.out.println("State changed to: SelectionState");
    }

    @Override
    public void chooseProduct(VendingMachine machine, int codeNumber) throws Exception {
        for (ItemShelf itemShelf : machine.getInventory().getItemShelves()) {
            if (itemShelf.getCode() == codeNumber) {
                if (itemShelf.isSoldOut()) {
                    System.out.println("Item is sold out. Please choose another product.");
                } else {
                    System.out.println("Product selected: " + itemShelf.getCode());
                    machine.setState(new DispenseState(machine, codeNumber));
                }
            }
        }
    }
}
