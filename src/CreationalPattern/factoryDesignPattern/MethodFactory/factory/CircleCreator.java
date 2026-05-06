package CreationalPattern.factoryDesignPattern.MethodFactory.factory;

import CreationalPattern.factoryDesignPattern.MethodFactory.context.Circle;
import CreationalPattern.factoryDesignPattern.MethodFactory.context.Shape;

public class CircleCreator extends ShapeFactory{

    @Override
    public Shape createShape() {
        return new Circle();
    }
}
