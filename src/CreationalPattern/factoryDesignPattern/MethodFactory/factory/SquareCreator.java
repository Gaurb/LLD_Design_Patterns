package CreationalPattern.factoryDesignPattern.MethodFactory.factory;

import CreationalPattern.factoryDesignPattern.MethodFactory.context.Shape;
import CreationalPattern.factoryDesignPattern.MethodFactory.context.Square;

public class SquareCreator extends ShapeFactory{
    @Override
    public Shape createShape() {
        return new Square();
    }
}
