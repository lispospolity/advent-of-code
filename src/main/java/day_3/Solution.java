package day_3;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Solution {

    private List<Set<Point>> squaresFound = new ArrayList<>();

    public int getPartOne() {
        int counter = 0;

        char[][] forest = getInputToMap();

        for (int y = 0; y < forest.length; y++) {
            char[] forestLine = forest[y];

            for (int x = 0; x < forestLine.length; x++) {
                char spot = forestLine[x];
                if (spot != '#') continue;

                int left = x;
                int right = x+1;
                if (right >= forestLine.length) continue;

                while (right < forestLine.length) {
                    if (forestLine[right] != '#') {
                        right++;
                        continue;
                    }
                    int distance = right - left;

                    if (y+distance >= forest.length) break;
                    if (forest[y+distance][left] == '#' && forest[y+distance][right] == '#') counter++;
                    right++;
                }
            }

        }

        return counter;
    }

    public int getPartTwo() {
        char[][] forest = getInputToMap();
        List<Point> hashes = new ArrayList<>();

        for (int y = 0; y < forest.length; y++) {
            char[] forestLine = forest[y];

            for (int x = 0; x < forestLine.length; x++) {
                char spot = forestLine[x];
                if (spot != '#') continue;

                hashes.add(new Point(x, y));
            }
        }
        int counter = 0;

        for (Point firstHash: hashes) {

            for (Point secondHash : hashes) {
                if (firstHash.equals(secondHash)) continue;

                //smaller than because y is inverted
                if (secondHash.getY() < firstHash.getY()) continue;

                Simple simple = new Simple(firstHash, secondHash);
                List<Simple> possibilities = Square.getPossiblePoints(simple);

                for (Simple possibility : possibilities) {
                    Point point1 = possibility.getPoint1();
                    Point point2 = possibility.getPoint2();

                    //out of bounds guards
                    if (point1.getX() < 0 || point1.getX() >= forest.length) continue;
                    if (point1.getY() < 0 || point1.getY() >= forest.length) continue;
                    if (point2.getX() < 0 || point2.getX() >= forest.length) continue;
                    if (point2.getY() < 0 || point2.getY() >= forest.length) continue;

                    //duplication checks (only allow for squares below the highest hash)
                    if (point1.getY() <= firstHash.getY()) continue;
                    if (point2.getY() <= firstHash.getY()) continue;

                    if (forest[point1.getY()][point1.getX()] == '#' && forest[point2.getY()][point2.getX()] == '#') {
                        if (isInList(firstHash, secondHash, point1, point2)) continue;

                        addToList(firstHash, secondHash, point1, point2);
                        counter++;
                    }
                }

            }
        }

        return counter/2;
    }

    public int getPartTwoOptimized() {
        // this current code is duplicating every square it finds so an optimized solution is just dividing them by 2

        char[][] forest = getInputToMap();
        List<Point> hashes = new ArrayList<>();

        for (int y = 0; y < forest.length; y++) {
            char[] forestLine = forest[y];

            for (int x = 0; x < forestLine.length; x++) {
                char spot = forestLine[x];
                if (spot != '#') continue;

                hashes.add(new Point(x, y));
            }
        }
        int counter = 0;

        for (Point firstHash: hashes) {

            for (Point secondHash : hashes) {
                if (firstHash.equals(secondHash)) continue;

                //smaller than because y is inverted
                if (secondHash.getY() < firstHash.getY()) continue;

                Simple simple = new Simple(firstHash, secondHash);
                List<Simple> possibilities = Square.getPossiblePoints(simple);

                for (Simple possibility : possibilities) {
                    Point point1 = possibility.getPoint1();
                    Point point2 = possibility.getPoint2();

                    //out of bounds guards
                    if (point1.getX() < 0 || point1.getX() >= forest.length) continue;
                    if (point1.getY() < 0 || point1.getY() >= forest.length) continue;
                    if (point2.getX() < 0 || point2.getX() >= forest.length) continue;
                    if (point2.getY() < 0 || point2.getY() >= forest.length) continue;

                    //duplication checks (only allow for squares below the highest hash)
                    if (point1.getY() <= firstHash.getY()) continue;
                    if (point2.getY() <= firstHash.getY()) continue;

                    if (forest[point1.getY()][point1.getX()] == '#' && forest[point2.getY()][point2.getX()] == '#') {
                        counter++;
                    }
                }

            }
        }

        return counter/2;
    }

    private void addToList(Point point1, Point point2, Point point3, Point point4) {
        Set<Point> points = new HashSet<>();

        points.add(point1);
        points.add(point2);
        points.add(point3);
        points.add(point4);

        squaresFound.add(points);
    }

    private boolean isInList(Point point1, Point point2, Point point3, Point point4) {
        for (Set<Point> points : squaresFound) {
            int matched = 0;
            for (Point point : points) {
                if (point.equals(point1)) matched++;
                if (point.equals(point2)) matched++;
                if (point.equals(point3)) matched++;
                if (point.equals(point4)) matched++;
            }

            if (matched != 4) continue;

            return true;
        }
        return false;
    }

    private char[][] getInputToMap() {
        try (FileReader fileReader = new FileReader("src/main/java/day_3/input.txt")) {
            List<String> lines = fileReader.readAllLines();

            char[][] map = new char[lines.size()][lines.getFirst().length()];

            int y = 0;
            for (String line : lines) {
                for (int x = 0; x < line.length(); x++) {
                    char character = line.charAt(x);

                    map[y][x] = character;
                }
                y++;
            }

            return map;
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
