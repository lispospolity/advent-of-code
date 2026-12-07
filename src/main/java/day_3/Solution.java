package day_3;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Solution {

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
        //currently duplicating, outcome: 10610, very far from the desired output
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
                if (secondHash.getY() < firstHash.getY()) continue;

                Simple simple = new Simple(firstHash, secondHash);
                List<Simple> possibilities = Square.getPossiblePoints(simple);

                for (Simple possibility : possibilities) {
                    Point point1 = possibility.getPoint1();
                    Point point2 = possibility.getPoint2();

                    if (point1.getX() < 0 || point1.getX() >= forest.length) continue;
                    if (point1.getY() < 0 || point1.getY() >= forest.length) continue;
                    if (point2.getX() < 0 || point2.getX() >= forest.length) continue;
                    if (point2.getY() < 0 || point2.getY() >= forest.length) continue;

                    if (forest[point1.getY()][point1.getX()] == '#' && forest[point2.getY()][point2.getX()] == '#') {
                        counter++;
                    }
                }

            }
        }

        return counter;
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
