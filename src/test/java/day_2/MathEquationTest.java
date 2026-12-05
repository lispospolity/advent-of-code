package day_2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MathEquationTest {

    @Test
    void test1() {
        int allSteps = 12;
        int desiredPlace = 0;

        Assertions.assertEquals(6, calculateStep(allSteps, desiredPlace));
    }

    @Test
    void test2() {
        int allSteps = 18;
        int desiredPlace = 1;

        Assertions.assertEquals(1, calculateStep(allSteps, desiredPlace));
    }

    @Test
    void test3() {
        int allSteps = 3;
        int desiredPlace = 0;

        Assertions.assertEquals(3, calculateStep(allSteps, desiredPlace));
    }

    @Test
    void test4() {
        int allSteps = 2;
        int desiredPlace = 5;

        Assertions.assertEquals(3, calculateStep(allSteps, desiredPlace));
    }


    int calculateStep(int allSteps, int desiredPlace) {
        int amount = 6;

        int currentPlace = allSteps % amount;

        if (desiredPlace <= currentPlace) {
            return (amount - currentPlace) + desiredPlace;
        } else {
            return desiredPlace - currentPlace;
        }
    }
}
