package day_3;

import java.io.FileReader;
import java.io.IOException;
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
        if (true) throw new UnsupportedOperationException("Not implemented yet");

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
