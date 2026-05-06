package CreationalPattern.singletonDesignPattern;

import CreationalPattern.singletonDesignPattern.eagerInitialization.EagerSingleton;
import CreationalPattern.singletonDesignPattern.normal.NormalSingleton;
import CreationalPattern.singletonDesignPattern.threadSafe.Singleton;
import CreationalPattern.singletonDesignPattern.threadSafe.SingletonBetter;

public class SingletonMain {
    public static void main(String[] args) {
        EagerSingleton eagerSingleton1 = EagerSingleton.getInstance();
        EagerSingleton eagerSingleton2 = EagerSingleton.getInstance();

        NormalSingleton normalSingleton1 = NormalSingleton.getInstance();
        NormalSingleton normalSingleton2 = NormalSingleton.getInstance();

        Singleton singleton1 = Singleton.getInstance();
        Singleton singleton2 = Singleton.getInstance();

        SingletonBetter singletonBetter1 = SingletonBetter.getInstance();
        SingletonBetter singletonBetter2 = SingletonBetter.getInstance();

    }
}
