public class Rectangle extends Shape {
    //fields
    private double length;
    private double width;

    //constructor
public Rectangle(double length, double width) {
    super("Rectangle");
    this.length = length;
    this.width = width;
}
    //methods

    public double getLength() {
        return length;
    }
    public double getWidth() {
        return width;
    }

    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public double getPerimeter() {
        return 2 * (length + width);
    }
}

