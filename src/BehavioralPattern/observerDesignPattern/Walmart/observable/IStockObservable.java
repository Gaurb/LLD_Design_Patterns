package BehavioralPattern.observerDesignPattern.Walmart.observable;

import BehavioralPattern.observerDesignPattern.Walmart.observer.IStockObserver;

public interface IStockObservable {
    void addObserver(IStockObserver observer);
    void removeObserver(IStockObserver observer);
    void notifyObservers();
    void setStockCount(int count);
    int getAvailableStockCount();
}
