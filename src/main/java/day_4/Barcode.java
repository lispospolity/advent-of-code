package day_4;

import java.util.Arrays;

public class Barcode {

    private String initialBarcode;

    private int shortestLength;
    public int getShortestLength() {
        return shortestLength;
    }

    public Barcode(String initialBarcode) {
        this.initialBarcode = initialBarcode;

        buildBarcode();
    }

    private void buildBarcode() {
        char[] barcodeArray = initialBarcode.toCharArray();

        shortestLength = findShortestCode(barcodeArray, 1);
    }

    private int findShortestCode(char[] barcodeArray, int groupLength) {
        while (groupLength <= barcodeArray.length) {
            char[] paddedArray = applyPaddingToArray(barcodeArray, groupLength);
            char[][] arrays = splitArrayToGroups(paddedArray, groupLength);

            try {
                mergeArrays(arrays);
                break;
            } catch (InvalidMergeException ex) {
                groupLength++;
            }
        }

        return groupLength;
    }

    private char[] applyPaddingToArray(char[] array, int desiredDivisor) {
        if (array.length % desiredDivisor == 0) return array;

        int remainder = array.length % desiredDivisor;
        int padding = (desiredDivisor - remainder) % desiredDivisor;
        int desiredLength = array.length + padding;

        char[] paddedArray = new char[desiredLength];

        for (int i = 0; i < paddedArray.length; i++) {
            if (i >= array.length) {
                paddedArray[i] = '?';
                continue;
            }

            paddedArray[i] = array[i];
        }

        return paddedArray;
    }

    /**
     *
     * @param charArray must be divisible by groupLength
     * @param groupLength length of groups taken out of charArray, cannot be 0
     * @return array of arrays of length groupLength
     */
    private char[][] splitArrayToGroups(char[] charArray, int groupLength) {
        if (groupLength == 0) throw new IllegalArgumentException("Expected groupLength to be not 0");
        if (charArray.length % groupLength != 0) throw new IllegalArgumentException("Expected charArray to be divisible by groupLength");

        char[][] arrays = new char[charArray.length/groupLength][groupLength];
        for (int i = 0; i < arrays.length; i++) {

            for (int groupIndex = 0; groupIndex < groupLength; groupIndex++) {
                int originalArrayIndex = (groupLength * i) + groupIndex;

                arrays[i][groupIndex] = charArray[originalArrayIndex];
            }
        }

        return arrays;
    }

    private char[] mergeArrays(char[][] arrays) {
        char[] merged = arrays[0];

        for (int i = 1; i < arrays.length; i++) {
            merged = mergeTwoArrays(merged, arrays[i]);
        }

        return merged;
    }

    private char[] mergeTwoArrays(char[] first, char[] second) {
        if (first.length != second.length) throw new IllegalArgumentException("Expected two arrays to have the same length");

        char[] merged = new char[first.length];

        for (int i = 0; i < first.length; i++) {
            if (first[i] != '?' && second[i] != '?' && first[i] != second[i])
                throw new InvalidMergeException("Merge conflict occurred with arrays: "+ Arrays.toString(first) + ", " + Arrays.toString(second));

            merged[i] = first[i] != '?' ? first[i] : second[i];
        }

        return merged;
    }
}