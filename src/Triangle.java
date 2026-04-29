public class Triangle implements Shape {
    private Point p1, p2, p3;

    public Triangle(Point p1, Point p2, Point p3) { this.p1 = p1; this.p2 = p2; this.p3 = p3; }

    public Point getP1() { return p1; }
    public Point getP2() { return p2; }
    public Point getP3() { return p3; }

    @Override public double area() {
        double a = p1.distance(p2), b = p2.distance(p3), c = p3.distance(p1);
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    @Override public double perimeter() { return p1.distance(p2) + p2.distance(p3) + p3.distance(p1); }
    @Override public double distance(Point other) { return p1.distance(other); }
    @Override public void move(double dx, double dy) { p1.move(dx, dy); p2.move(dx, dy); p3.move(dx, dy); }
}