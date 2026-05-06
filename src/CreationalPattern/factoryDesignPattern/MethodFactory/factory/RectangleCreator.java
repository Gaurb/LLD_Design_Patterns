package CreationalPattern.factoryDesignPattern.MethodFactory.factory;

import CreationalPattern.factoryDesignPattern.MethodFactory.context.Rectangle;
import CreationalPattern.factoryDesignPattern.MethodFactory.context.Shape;

public class RectangleCreator extends ShapeFactory{
    @Override
    public Shape createShape() {
        return new Rectangle();
    }
}
