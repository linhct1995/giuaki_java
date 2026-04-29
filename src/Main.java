import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(new Point(0, 0), 5));
        shapes.add(new Rectangle(new Point(1, 1), 4, 6));
        shapes.add(new Triangle(new Point(0, 0), new Point(3, 0), new Point(0, 4)));

        for (Shape s : shapes) {
            System.out.println("Hình: " + s.getClass().getSimpleName());
            System.out.println("Diện tích: " + String.format("%.2f", s.area()));
            System.out.println("Chu vi: " + String.format("%.2f", s.perimeter()));
            System.out.println("--------------------");
        }
    }
}