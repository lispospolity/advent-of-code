package day_5;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Solution {

    public int getPartOne() {
        int sum = 0;

        String[] strOperations = getInput();

        List<Operation> operations = new ArrayList<>();
        for (String opr : strOperations) {
            operations.add(new Operation(opr));
        }

        HashSet<Integer> results = new HashSet<>();

        for (int i = 1; i <= 3; i++) {
            sum += explorePartOne(operations, 0, i, results);
        }

        return sum;
    }

    public int getPartTwo() {
        int sum = 0;

        String[] strOperations = getInput();

        List<Operation> operations = new ArrayList<>();
        for (String opr : strOperations) {
            operations.add(new Operation(opr));
        }

        HashSet<Integer> results = new HashSet<>();
        results.add(0);

        explorePartTwo(operations, 0, results);

        for (Integer num : results) {
            sum += num;
        }

        return sum;
    }

    private int explorePartOne(List<Operation> operations, int currentValue, int depth, HashSet<Integer> results) {
        if (depth == 0) {
            if (results.contains(currentValue)) return 0;

            results.add(currentValue);
            return currentValue;
        }
        int sum = 0;
        for (Operation operation : operations) {
            int result = operation.performAction(currentValue);

            sum += explorePartOne(operations, result, depth - 1, results);
        }

        return sum;
    }

    private void explorePartTwo(List<Operation> operations, int currentValue, HashSet<Integer> results) {
        for (Operation operation : operations) {
            int result = operation.performAction(currentValue);

            if (results.add(result)) {
                explorePartTwo(operations, result, results);
            }
        }
    }

    private String[] getInput() {
        try (FileReader fileReader = new FileReader("src/main/java/day_5/input.txt")) {
            return fileReader.readAllAsString().split(" ");
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
