package CreationalPattern.singletonDesignPattern.normal;

public class NormalSingleton {
    private static NormalSingleton instance;

    private NormalSingleton(){
        System.out.println("Normal Singleton: New Object created");
    }

    public static NormalSingleton getInstance(){
        if(instance == null){
            instance = new NormalSingleton();
        }
        return instance;
    }
}
