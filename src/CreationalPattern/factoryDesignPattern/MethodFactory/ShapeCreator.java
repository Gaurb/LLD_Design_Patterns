package CreationalPattern.factoryDesignPattern.MethodFactory;

import CreationalPattern.factoryDesignPattern.MethodFactory.context.Shape;
import CreationalPattern.factoryDesignPattern.MethodFactory.factory.CircleCreator;
import CreationalPattern.factoryDesignPattern.MethodFactory.factory.RectangleCreator;
import CreationalPattern.factoryDesignPattern.MethodFactory.factory.ShapeFactory;
import CreationalPattern.factoryDesignPattern.MethodFactory.factory.SquareCreator;

public class ShapeCreator {
    public static Shape getShape(ShapeType type){
        ShapeFactory factory = null;
        if(type == null) return null;

        switch (type){
            case ShapeType.CIRCLE -> factory = new CircleCreator();
            case ShapeType.RECTANGLE -> factory = new RectangleCreator();
            case ShapeType.SQUARE -> factory = new SquareCreator();
            default -> {
                return null;
            }
        }
        return factory.createShape();
    }

}
