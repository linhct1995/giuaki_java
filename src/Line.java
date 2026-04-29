public class Line implements Shape {
    private Point p1, p2;

    public Line(Point p1, Point p2) { this.p1 = p1; this.p2 = p2; }

    public Point getP1() { return p1; }
    public void setP1(Point p1) { this.p1 = p1; }
    public Point getP2() { return p2; }
    public void setP2(Point p2) { this.p2 = p2; }

    @Override public double area() { return 0; }
    @Override public double perimeter() { return p1.distance(p2); }
    @Override public double distance(Point other) { return 0; }
    @Override public void move(double dx, double dy) { p1.move(dx, dy); p2.move(dx, dy); }
}