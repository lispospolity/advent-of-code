package day_6;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class Solution {

    public int getPartOne() {
        List<String> input = getInput();

        LightGrid lightGrid = new LightGrid(input);

        return lightGrid.getCenter().getId();
    }

    public Point getPartTwo() {
        List<String> input = getInput();

        LightGrid lightGrid = new LightGrid(input);

        return lightGrid.getCoordsOfLight(2026);
    }

    private List<String> getInput() {
        try (FileReader fileReader = new FileReader("src/main/java/day_6/input.txt")) {
            return fileReader.readAllLines();
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
