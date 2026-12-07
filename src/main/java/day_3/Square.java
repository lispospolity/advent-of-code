package day_3;

import java.util.ArrayList;
import java.util.List;

public class Square {
    private final Point pointA;
    private final Point pointB;
    private final Point pointC;
    private final Point pointD;

    public Point getPointA() {
        return pointA;
    }
    public Point getPointB() {
        return pointB;
    }
    public Point getPointC() {
        return pointC;
    }
    public Point getPointD() {
        return pointD;
    }

    public Square(Point pointA, Point pointB, Point pointC, Point pointD) {
        Simple diagonal1 = new Simple(pointA, pointC);
        Simple diagonal2 = new Simple(pointB, pointD);
        if (diagonal1.length() != diagonal2.length()) throw new IllegalArgumentException("Invalid square parameters (diagonals don't match)");

        Simple edgeAB = new Simple(pointA, pointB);
        Simple edgeBC = new Simple(pointB, pointC);
        Simple edgeCD = new Simple(pointC, pointD);
        Simple edgeDA = new Simple(pointD, pointA);
        if (
                edgeAB.length() != edgeBC.length() ||
                edgeBC.length() != edgeCD.length() ||
                edgeCD.length() != edgeDA.length() ||
                edgeDA.length() != edgeAB.length()
        ) throw new IllegalArgumentException("Invalid square parameters (edges not equal)");

        this.pointA = pointA;
        this.pointB = pointB;
        this.pointC = pointC;
        this.pointD = pointD;
    }

    public static List<Simple> getPossiblePoints(Simple simple) {
        Point point1 = simple.getPoint1();
        Point point2 = simple.getPoint2();

        int xDiff = point1.getX() - point2.getX();
        int yDiff = point1.getY() - point2.getY();

        List<Simple> points = new ArrayList<>();

        Simple possibility1 = new Simple(
                new Point(point1.getX()+yDiff, point1.getY()-xDiff),
                new Point(point2.getX()+yDiff, point2.getY()-xDiff)
        );
        points.add(possibility1);

        Simple possibility2 = new Simple(
                new Point(point1.getX()-yDiff, point1.getY()+xDiff),
                new Point(point2.getX()-yDiff, point2.getY()+xDiff)
        );
        points.add(possibility2);

        return points;
    }
}
