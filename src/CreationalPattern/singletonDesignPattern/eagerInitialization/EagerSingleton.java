package CreationalPattern.singletonDesignPattern.eagerInitialization;

public class EagerSingleton {
    private static final EagerSingleton instance = new EagerSingleton();

    private EagerSingleton(){
        System.out.println("Eager Singleton: New Object Created");
    }

    public static EagerSingleton getInstance(){
        return instance;
    }

}
