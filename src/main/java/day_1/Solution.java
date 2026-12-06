package day_1;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Solution {
    public int getPartOne() throws NullPointerException {
        List<Integer> input = getInput();

        HashMap<Integer, Count> numberCount = new HashMap<>();

        for (Integer num : input) {
            if (!numberCount.containsKey(num))
                numberCount.put(num, new Count(num, 1));
            else
                numberCount.get(num).addOne();
        }

        Count first = null;
        Count second = null;
        Count third = null;

        for (Count count : numberCount.values()) {
            if (first == null) {
                first = count;
                continue;
            } else if (second == null) {
                second = count;
                continue;
            } else if (third == null) {
                third = count;
                continue;
            }

            if (count.isBiggerThan(first)) {
                third = second;
                second = first;
                first = count;
            } else if (count.isBiggerThan(second)) {
                third = second;
                second = count;
            } else if (count.isBiggerThan(third)) {
                third = count;
            }
        }

        return first.getNumber() * second.getNumber() * third.getNumber();
    }

    public int getPartTwo() throws NullPointerException {
        List<Integer> input = getInput();

        HashMap<Integer, Count> numberCount = new HashMap<>();

        for (Integer num : input) {
            if (!numberCount.containsKey(num))
                numberCount.put(num, new Count(num, 1));
            else
                numberCount.get(num).addOne();
        }

        Count first = null;
        Count second = null;
        Count third = null;

        for (Count count : numberCount.values()) {
            if (first == null) {
                first = count;
                continue;
            } else if (second == null) {
                second = count;
                continue;
            } else if (third == null) {
                third = count;
                continue;
            }

            if (!count.isBiggerThan(first)) {
                third = second;
                second = first;
                first = count;
            } else if (!count.isBiggerThan(second)) {
                third = second;
                second = count;
            } else if (!count.isBiggerThan(third)) {
                third = count;
            }
        }

        return first.getNumber() * second.getNumber() * third.getNumber();
    }


    private List<Integer> getInput() {
        try (FileReader fileReader = new FileReader("src/main/java/day_1/input.txt")) {
            List<Integer> input = new ArrayList<>();
            for (String line : fileReader.readAllLines()) {
                input.add(Integer.parseInt(line));
            }

            return input;
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}