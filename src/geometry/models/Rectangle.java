
package geometry.models;

import geometry.interfaces.TwoDimensionalShape;
import geometry.exceptions.InvalidDimensionException;

public class Rectangle extends Shape implements TwoDimensionalShape {

    private final double length;
    private final double width;

    public Rectangle(double length, double width) {
        super("Rectangle");

        if (!Double.isFinite(length) || length <= 0) {
            throw new InvalidDimensionException(
                "Length must be a positive finite number."
            );
        }

        if (!Double.isFinite(width) || width <= 0) {
            throw new InvalidDimensionException(
                "Width must be a positive finite number."
            );
        }

        this.length = length;
        this.width = width;
    }

    public Rectangle(double side) {
        this(side, side);
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public double perimeter() {
        return 2 * (length + width);
    }

    public double diagonal() {
        return Math.sqrt(
            Math.pow(length, 2) + Math.pow(width, 2)
        );
    }

    @Override
    public void validate() {
        if (!Double.isFinite(length) || length <= 0 ||
            !Double.isFinite(width) || width <= 0) {

            throw new InvalidDimensionException(
                "Invalid rectangle dimensions."
            );
        }
    }

    @Override
    public String toString() {
        return String.format(
            "%s | Length: %.2f | Width: %.2f | Area: %.4f | Perimeter: %.4f | Diagonal: %.4f",
            getName(),
            length,
            width,
            area(),
            perimeter(),
            diagonal()
        );
    }
}
