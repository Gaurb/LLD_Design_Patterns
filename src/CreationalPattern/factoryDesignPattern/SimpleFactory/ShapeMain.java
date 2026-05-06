package CreationalPattern.factoryDesignPattern.SimpleFactory;

import CreationalPattern.factoryDesignPattern.SimpleFactory.context.Shape;

public class ShapeMain {
    public static void main(String[] args) {
        Shape circle = ShapeFactory.getShape(ShapeType.CIRCLE);
        Shape rectangle = ShapeFactory.getShape(ShapeType.RECTANGLE);
        Shape square = ShapeFactory.getShape(ShapeType.SQUARE);
        Shape parallelogram = ShapeFactory.getShape(ShapeType.PARALLELOGRAM);

        assert circle != null;
        circle.draw();
        assert rectangle != null;
        rectangle.draw();
        assert square != null;
        square.draw();
        assert parallelogram != null;
        parallelogram.draw();

    }
}
