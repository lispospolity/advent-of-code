package day_4;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class Solution {

    public int getPartOne() {
        List<String> codes = getInput();

        int sum = 0;
        for (String code : codes) {
            Barcode barcode = new Barcode(code);

            sum += barcode.getShortestLength();
        }

        return sum;
    }

    public int getPartTwo() {
        String code = getInputAsOneLine();

        Barcode barcode = new Barcode(code);

        return barcode.getShortestLength();
    }



    private List<String> getInput() {
        try (FileReader fileReader = new FileReader("src/main/java/day_4/input.txt")) {
            return fileReader.readAllLines();
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    private String getInputAsOneLine() {
        try (FileReader fileReader = new FileReader("src/main/java/day_4/input.txt")) {
            return fileReader.readAllAsString().replace("\n", "");
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
