package BehavioralPattern.stateDesignPattern.VendingMachine.state.impl;

import BehavioralPattern.stateDesignPattern.VendingMachine.context.VendingMachine;
import BehavioralPattern.stateDesignPattern.VendingMachine.state.Coin;
import BehavioralPattern.stateDesignPattern.VendingMachine.state.VendingMachineState;

import java.util.List;

public class HasMoney implements VendingMachineState {

        public HasMoney(){
            System.out.println("State changed to: HasMoney");
        }
        @Override
        public void insertCoin(VendingMachine machine, Coin coin) throws Exception {
            machine.getCoins().add(coin);
            System.out.println("Inserted coin: " + coin.value);
        }

        @Override
        public void clickOnStartProductSelectionButton(VendingMachine machine) throws Exception {
            machine.setState(new SelectionState());
        }

        @Override
        public List<Coin> refundFullMoney(VendingMachine machine) throws Exception {
            // by default nothing happens
            System.out.println("Refunding full money...");
            return machine.getCoins();
        }
}
