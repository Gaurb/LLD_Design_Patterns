package BehavioralPattern.observerDesignPattern.Walmart.observer;

import BehavioralPattern.observerDesignPattern.Walmart.observable.IStockObservable;

public class MobileAlertObserverImpl implements IStockObserver{

    String username;
    IStockObservable observable;

    public MobileAlertObserverImpl(String username,IStockObservable observable){
        this.username = username;
        this.observable = observable;
    }


    @Override
    public void update() {
        System.out.println("Mobile Alert: Stock level has changed!");
        sendMobileAlert("Wait is over! Your item are now in Stock...");
    }

    void sendMobileAlert(String message){
        System.out.println("Sending mobile alert to :"+ username);
        System.out.println("Content: "+ message);
        System.out.println("Available Stock: "+ observable.getAvailableStockCount());
    }
}
