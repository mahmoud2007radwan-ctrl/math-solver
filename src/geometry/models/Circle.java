package geometry.models;

import geometry.interfaces.TwoDimensionalShape;
import geometry.exceptions.InvalidDimensionException;

public class Circle extends Shape implements TwoDimensionalShape {

    private final double radius;

    public Circle(double radius) {
        super("Circle");

        if (radius <= 0 || !Double.isFinite(radius)) {
            throw new InvalidDimensionException(
                "Radius must be a positive finite number."
            );
        }

        this.radius = radius;
    }

    public Circle() {
        this(1.0);
    }

    
    public double getRadius() {
        return radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void validate() {
        if (radius <= 0 || !Double.isFinite(radius)) {
            throw new InvalidDimensionException(
                "Invalid circle radius."
            );
        }
    }

    @Override
    public String toString() {
        return String.format(
            "%s | Radius: %.2f | Area: %.4f | Circumference: %.4f",
            getName(),
            radius,
            area(),
            perimeter()
        );
    }

}
