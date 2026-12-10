package day_4;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BarcodeLogicTests {

    @Test
    void shortestLengthTest() {
        int expected = 1;

        String testCase = "?";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "??????";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "???r?????";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "?r?r?r?r";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "rrrrrr?";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());
    }

    @Test
    void lengthOfTwoTest() {
        int expected = 2;

        String testCase = "rg";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "???rg?????";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "???r??g???";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "????rg";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "rgrgrgrg";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "??rg??rg??";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());
    }

    @Test
    void lengthOfThreeTest() {
        int expected = 3;

        String testCase = "rgb";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "???r?g??";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "??r?g??";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "????rgb?";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "rggrggr";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());

        testCase = "rg?rg?rg???v";
        Assertions.assertEquals(expected, new Barcode(testCase).getShortestLength());
    }


}
