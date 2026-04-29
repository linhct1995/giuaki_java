public interface Shape {
    double area();
    double perimeter();
    double distance(Point other);
    void move(double dx, double dy);
}