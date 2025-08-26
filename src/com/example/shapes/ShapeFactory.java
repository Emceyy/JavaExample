package com.example.shapes;

// Factory Pattern'in uygulandığı yer.
public class ShapeFactory {

    public static Shape createShape(String shapeType, double... params) {
        if (shapeType == null || shapeType.isEmpty()) {
            return null;
        }

        switch (shapeType.toLowerCase()) {
            case "dikdörtgen":
                if (params.length == 2) {
                    return new Rectangle(params[0], params[1]);
                }
                break;
            case "daire":
                if (params.length == 1) {
                    return new Circle(params[0]);
                }
                break;
        }
        return null;
    }
}