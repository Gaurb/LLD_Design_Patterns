package BehavioralPattern.stateDesignPattern.VendingMachine.context;

import BehavioralPattern.stateDesignPattern.VendingMachine.state.Coin;
import BehavioralPattern.stateDesignPattern.VendingMachine.state.VendingMachineState;
import BehavioralPattern.stateDesignPattern.VendingMachine.state.impl.IdleState;

import java.util.ArrayList;
import java.util.List;

public class VendingMachine {
    public VendingMachineState state;
    public Inventory inventory;
    public List<Coin> coins;

    public VendingMachine(){
        this.state = new IdleState();
        this.inventory = new Inventory();
        coins = new ArrayList<>();
    }

    public VendingMachineState getState() {
        return state;
    }

    public void setState(VendingMachineState state) {
        this.state = state;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public List<Coin> getCoins() {
        return coins;
    }

    public void setCoins(List<Coin> coins) {
        this.coins = coins;
    }
}
