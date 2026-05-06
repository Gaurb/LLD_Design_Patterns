package BehavioralPattern.observerDesignPattern.Walmart.observable;

import BehavioralPattern.observerDesignPattern.Walmart.observer.IStockObserver;

import java.util.ArrayList;
import java.util.List;

public class IPhoneStockObservableImpl implements IStockObservable{

    List<IStockObserver> observers;
    int availableStock;

    public IPhoneStockObservableImpl(){
        observers = new ArrayList<>();
        availableStock = 0;
    }

    @Override
    public void addObserver(IStockObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(IStockObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for(IStockObserver observer: observers){
            observer.update();
        }
    }

    @Override
    public void setStockCount(int count) {
        if(count<=0){
            System.out.println("Invalid Stock Count");
            return;
        }
        availableStock += count;
        System.out.println("Added "+ count +" phones into the stock");
        notifyObservers();
    }

    @Override
    public int getAvailableStockCount(){
        return this.availableStock;
    }
}
