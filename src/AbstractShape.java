public abstract class AbstractShape implements Shape {
    protected Point position; // Điểm đại diện (tâm hoặc góc)

    public AbstractShape(Point position) { this.position = position; }

    public Point getPosition() { return position; }
    public void setPosition(Point position) { this.position = position; }

    @Override public void move(double dx, double dy) { position.move(dx, dy); }
}