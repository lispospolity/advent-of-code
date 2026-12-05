package day_2;

import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Solution {
    private final Color startingFrom = Color.RED;

    private Color[] colors;
    private HashMap<Character, Integer> colorReverseLookup;

    public Solution() {
        initColors();
    }

    public int get() {
        String moves = getInput();

        return calculateMoves(moves);
    }

    public int getLongest() {
        String moves = getInput();

        char[] rearranged = rearrange(moves.toCharArray());

        StringBuilder stringBuilder = new StringBuilder();
        for (char c : rearranged) {
            stringBuilder.append(c);
        }

        return calculateMoves(stringBuilder.toString());
    }

    private int calculateMoves(String moves) {
        int amountOfMoves = 0;

        int robotLocation = colorReverseLookup.get(startingFrom.getCode());
        for (int i = 0; i < moves.length(); i++) {
            char character = moves.charAt(i);
            Color color = Color.getByCode(character);
            if (color == Color.UNKNOWN) throw new IllegalArgumentException("Found an undefined color on char: " + character);

            int objective = colorReverseLookup.get(character);

            int step = calculateStep(robotLocation, objective);
            amountOfMoves += step;
            robotLocation = objective;
        }

        return amountOfMoves;
    }

    private int calculateStep(int currentLoc, int desiredLoc) {
        int amount = colors.length;

        if (desiredLoc <= currentLoc) {
            return (amount - currentLoc) + desiredLoc;
        } else {
            return desiredLoc - currentLoc;
        }
    }

    //recursive version
    private char[] rearrangeRecursive(char[] initial) {
        boolean swapped = false;

        List<Integer> priorityList = List.of(5, 0, 1, 2, 3, 4);
        for (int i = 0; i < initial.length - 1; i++) {
            char char1 = initial[i];
            char char2 = initial[i+1];

            Color color1 = Color.getByCode(char1);
            if (color1 == Color.UNKNOWN) continue;

            Color color2 = Color.getByCode(char2);
            if (color2 == Color.UNKNOWN) continue;

            int first = colorReverseLookup.get(char1);
            int second = colorReverseLookup.get(char2);

            if (priorityList.get(first) >= priorityList.get(second)) continue;

            initial[i] = char2;
            initial[i+1] = char1;

            swapped = true;
        }
        if (swapped) return rearrangeRecursive(initial);
        return initial;
    }

    //while version for fun
    private char[] rearrange(char[] initial) {
        boolean requiresSwap = true;

        List<Integer> priorityList = List.of(5, 0, 1, 2, 3, 4);

        while (requiresSwap) {
            boolean swapped = false;

            for (int i = 0; i < initial.length - 1; i++) {
                char char1 = initial[i];
                char char2 = initial[i+1];

                Color color1 = Color.getByCode(char1);
                if (color1 == Color.UNKNOWN) continue;

                Color color2 = Color.getByCode(char2);
                if (color2 == Color.UNKNOWN) continue;

                int first = colorReverseLookup.get(char1);
                int second = colorReverseLookup.get(char2);

                if (priorityList.get(first) >= priorityList.get(second)) continue;

                initial[i] = char2;
                initial[i+1] = char1;

                swapped = true;
            }

            if (!swapped) requiresSwap = false;
        }
        return initial;
    }

    private String getInput() {
        try (FileReader fileReader = new FileReader("src/main/java/day_2/input.txt")) {
            return fileReader.readAllAsString();
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    private void initColors() {
        colors = new Color[Color.getAmount()];
        colors[0] = Color.RED;
        colors[1] = Color.ORANGE;
        colors[2] = Color.YELLOW;
        colors[3] = Color.GREEN;
        colors[4] = Color.BLUE;
        colors[5] = Color.VIOLET;

        colorReverseLookup = new HashMap<>();
        colorReverseLookup.put(Color.RED.getCode(), 0);
        colorReverseLookup.put(Color.ORANGE.getCode(), 1);
        colorReverseLookup.put(Color.YELLOW.getCode(), 2);
        colorReverseLookup.put(Color.GREEN.getCode(), 3);
        colorReverseLookup.put(Color.BLUE.getCode(), 4);
        colorReverseLookup.put(Color.VIOLET.getCode(), 5);
    }
}
