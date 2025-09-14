public class Circle extends Shape  {
    //fields
private double readius;

    //constructor
    public Circle(double readius) {
        super("Circle");
        this.readius = readius;
    }

    //methods

    public double getRadius() {
        return readius;
    }
    @Override
    public double getArea() {
        return Math.PI * readius * readius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * readius;
    }
}
