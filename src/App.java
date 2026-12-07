import geometry.models.Circle;
import geometry.models.Rectangle;

public class App {
    public static void main(String[] args) throws Exception {
        Circle circle = new Circle(5);

        System.out.println(circle);

        System.out.println("Radius: " + circle.getRadius());

        System.out.println("Area: " + circle.area());

        System.out.println("Circumference: " + circle.perimeter());
        System.out.println("===========================================================================");
        Rectangle rectangle = new Rectangle(10, 5);

        System.out.println(rectangle);

        System.out.println("Length: " + rectangle.getLength());

        System.out.println("Width: " + rectangle.getWidth());

        System.out.println("Area: " + rectangle.area());

        System.out.println("Perimeter: " + rectangle.perimeter());

        System.out.println("Diagonal: " + rectangle.diagonal());
    }
}
