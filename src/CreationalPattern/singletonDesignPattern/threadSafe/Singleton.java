package CreationalPattern.singletonDesignPattern.threadSafe;

public class Singleton {
    private static Singleton instance;

    private Singleton(){
        System.out.println("Thread Safe Singleton: New Object Created");
    }

    public static synchronized Singleton getInstance(){
        if(instance == null){
            instance = new Singleton();
        }
        return instance;
    }

}
