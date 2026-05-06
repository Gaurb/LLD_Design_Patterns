package CreationalPattern.factoryDesignPattern.MethodFactory.context;

public class Square implements Shape {
    @Override
    public void draw() {
        System.out.println("Square Drawn");
    }
}
