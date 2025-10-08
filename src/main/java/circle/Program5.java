package circle;

public class Program5 {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new rectangle(4, 6);

        System.out.println("Circle Area: " + circle.area());
        System.out.println("Circle Perimeter: " + circle.perimeter());
        System.out.println("Rectangle Area: " + rectangle.area());
        System.out.println("Rectangle Perimeter: " + rectangle.perimeter());
    }
}
