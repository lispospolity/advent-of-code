package day_3;

import java.util.Objects;

public class Simple {
    private final Point point1;
    private final Point point2;
    public Point getPoint1() {
        return point1;
    }
    public Point getPoint2() {
        return point2;
    }

    public double length() {
        return Math.sqrt(
                Math.pow(point2.getX() - point1.getX(), 2) + Math.pow(point2.getY() - point1.getY(), 2));
    }

    public Simple(Point point1, Point point2) {
        this.point1 = point1;
        this.point2 = point2;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Simple simple)) return false;
        return Objects.equals(point1, simple.point1) && Objects.equals(point2, simple.point2);
    }

    @Override
    public int hashCode() {
        return Objects.hash(point1, point2);
    }
}
