package BehavioralPattern.observerDesignPattern.Walmart.observer;

import BehavioralPattern.observerDesignPattern.Walmart.observable.IStockObservable;

public class EmailAlertObserverImpl implements IStockObserver {
    IStockObservable observable;
    String email;

    public EmailAlertObserverImpl(String email,IStockObservable observable){
        this.email = email;
        this.observable = observable;
    }

    @Override
    public void update() {
        System.out.println("Email Alert: Stock level has changed!");
        sendEmail("Wait is over! Your item are now in Stock...");
    }

    void sendEmail(String message){
        System.out.println("Sending email to: "+ email);
        System.out.println("Content: "+ message);
        System.out.println("Available Stock: "+ observable.getAvailableStockCount());
    }
}
