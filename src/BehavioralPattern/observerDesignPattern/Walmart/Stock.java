package BehavioralPattern.observerDesignPattern.Walmart;

import BehavioralPattern.observerDesignPattern.Walmart.observable.IPhoneStockObservableImpl;
import BehavioralPattern.observerDesignPattern.Walmart.observable.IStockObservable;
import BehavioralPattern.observerDesignPattern.Walmart.observer.EmailAlertObserverImpl;
import BehavioralPattern.observerDesignPattern.Walmart.observer.IStockObserver;
import BehavioralPattern.observerDesignPattern.Walmart.observer.MobileAlertObserverImpl;

public class Stock {
    public static void main(String[] args) {
        IStockObservable iphoneStock = new IPhoneStockObservableImpl();
        IStockObserver observer1 = new MobileAlertObserverImpl("Gavra",iphoneStock);
        IStockObserver observer2 = new EmailAlertObserverImpl("xyz@gmail.com",iphoneStock);
        IStockObserver observer3 = new MobileAlertObserverImpl("abc",iphoneStock);

        iphoneStock.addObserver(observer1);
        iphoneStock.addObserver(observer2);
        iphoneStock.addObserver(observer3);

        iphoneStock.setStockCount(10);

        iphoneStock.removeObserver(observer1);

        iphoneStock.setStockCount(5);

    }
}
