package CreationalPattern.factoryDesignPattern.SimpleFactory;

import CreationalPattern.factoryDesignPattern.SimpleFactory.context.*;

public class ShapeFactory {
    public static Shape getShape(ShapeType type){
        switch (type) {
            case ShapeType.CIRCLE:
                return new Circle();
            case ShapeType.PARALLELOGRAM:
                return new Parallelogram();
            case ShapeType.RECTANGLE:
                return new Rectangle();
            case ShapeType.SQUARE:
                return new Square();
            default:
                System.out.println("Invalid Shape");
                break;
        }
        return null;
    }

}
