public class Point implements Shape {
    private double x, y;

    public Point(double x, double y) { this.x = x; this.y = y; }

    // Getters & Setters
    public double getX() { return x; }
    public void setX(double x) { this.x = x; }
    public double getY() { return y; }
    public void setY(double y) { this.y = y; }

    @Override public double area() { return 0; }
    @Override public double perimeter() { return 0; }
    @Override public double distance(Point other) {
        return Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
    }
    @Override public void move(double dx, double dy) { this.x += dx; this.y += dy; }
}