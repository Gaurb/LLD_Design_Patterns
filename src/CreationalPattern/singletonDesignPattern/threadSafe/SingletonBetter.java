package CreationalPattern.singletonDesignPattern.threadSafe;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class SingletonBetter {
    private static SingletonBetter instance;
    private final static Lock lock = new ReentrantLock();

    private SingletonBetter(){
        System.out.println("Better Thread safe singleton: New Object created");
    }

    public static SingletonBetter getInstance(){
        try {
            if (instance == null) {
                lock.lock();
                if (instance == null) {
                    instance = new SingletonBetter();
                }
            }
        }finally {
            lock.unlock();
        }
        return instance;
    }


}
