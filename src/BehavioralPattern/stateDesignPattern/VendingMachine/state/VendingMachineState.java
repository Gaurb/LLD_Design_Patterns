package BehavioralPattern.stateDesignPattern.VendingMachine.state;

import BehavioralPattern.stateDesignPattern.VendingMachine.context.Item;
import BehavioralPattern.stateDesignPattern.VendingMachine.context.VendingMachine;

import java.util.List;

public interface VendingMachineState {
    default void clickOnInsertCoinButton(VendingMachine machine) throws Exception {
        // by default nothing happens
    }

    default void clickOnStartProductSelectionButton(VendingMachine machine) throws Exception {
        // by default nothing happens
    }

    default void insertCoin(VendingMachine machine, Coin coin) throws Exception {
        // by default nothing happens
    }

    default void chooseProduct(VendingMachine machine, int codeNumber) throws Exception {
        // by default nothing happens
    }

    default int getChange(int returnChangeMoney) throws Exception {
        // by default nothing happens
        return 0;
    }

    default Item dispenseProduct(VendingMachine machine, int codeNumber) throws Exception {
        // by default nothing happens
        return null;
    }

    default List<Coin> refundFullMoney(VendingMachine machine) throws Exception {
        // by default nothing happens
        return null;
    }

    default void updateInventory(VendingMachine machine, Item item, int codeNumber) throws Exception {
        // by default nothing happens
    }

}
