package CreationalPattern.factoryDesignPattern.SimpleFactory.context;

public class Square implements Shape {
    @Override
    public void draw() {
        System.out.println("Square Drawn");
    }
}
