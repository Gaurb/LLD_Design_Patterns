package BehavioralPattern.stateDesignPattern.VendingMachine.state.impl;

import BehavioralPattern.stateDesignPattern.VendingMachine.context.Item;
import BehavioralPattern.stateDesignPattern.VendingMachine.context.VendingMachine;
import BehavioralPattern.stateDesignPattern.VendingMachine.state.VendingMachineState;

public class IdleState implements VendingMachineState {

    @Override
    public void clickOnInsertCoinButton(VendingMachine machine) throws Exception {
        machine.setState(new HasMoney());
    }

    @Override
    public void updateInventory(VendingMachine machine, Item item, int codeNumber) throws Exception {
        machine.getInventory().addItem(item,codeNumber);
    }
}
