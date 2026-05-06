package CreationalPattern.factoryDesignPattern.MethodFactory;

import CreationalPattern.factoryDesignPattern.MethodFactory.context.Shape;

public class ShapeMain {
    public static void main(String[] args) {
        Shape circle = ShapeCreator.getShape(ShapeType.CIRCLE);
        Shape square = ShapeCreator.getShape(ShapeType.SQUARE);
        Shape rectangle = ShapeCreator.getShape(ShapeType.RECTANGLE);

        circle.draw();
        square.draw();
        rectangle.draw();
    }
}
