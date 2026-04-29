public class Rectangle extends AbstractShape {
    private double width, height;

    public Rectangle(Point topLeft, double width, double height) {
        super(topLeft); this.width = width; this.height = height;
    }

    public double getWidth() { return width; }
    public void setWidth(double width) { this.width = width; }
    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }

    @Override public double area() { return width * height; }
    @Override public double perimeter() { return 2 * (width + height); }
    @Override public double distance(Point other) { return position.distance(other); }
}