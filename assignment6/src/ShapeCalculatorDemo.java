public class ShapeCalculatorDemo {
    public static void main(String[] args) {
        System.out.println("--- Geometric Shape Calculator Demo ---");
        System.out.println("- Calculating Area and Perimeter for Various Shapes ---");

        Circle circle1 = new Circle(5);
        Rectangle rectangle1 = new Rectangle(4, 6);
        Circle circle2 = new Circle(2.5);

        Shape[] shapes = {circle1, rectangle1, circle2};

        for (Shape s : shapes) {
            System.out.printf("Shape: %s%n", s.getName());
            System.out.printf("Area: %.2f%n", s.getArea());
            System.out.printf("Perimeter: %.2f%n", s.getPerimeter());
        }

        System.out.println("- Specific Shape Details -");
        System.out.printf("Circle 1 Radius: %.1f%n", circle1.getRadius());
        System.out.printf("Rectangle 1 Length: %.1f, Width: %.1f%n",
                rectangle1.getLength(), rectangle1.getWidth());
        System.out.printf("Circle 2 Radius: %.1f%n", circle2.getRadius());

        System.out.println("- End of Demo ---");
    }
}
