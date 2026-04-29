public class Circle extends AbstractShape {
    private double radius;

    public Circle(Point center, double radius) { super(center); this.radius = radius; }

    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }

    @Override public double area() { return Math.PI * radius * radius; }
    @Override public double perimeter() { return 2 * Math.PI * radius; }
    @Override public double distance(Point other) { return position.distance(other) - radius; }
}