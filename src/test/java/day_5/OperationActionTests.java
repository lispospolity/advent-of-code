package day_5;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class OperationActionTests {

    @Test
    void action_appendA() {
        Operation operation = new Operation("[3]");

        Assertions.assertEquals(3, operation.performAction(0));

        Assertions.assertEquals(33, operation.performAction(3));
    }

    @Test
    void action_timesA() {
        Operation operation = new Operation("[*11]");

        Assertions.assertEquals(0, operation.performAction(0));

        Assertions.assertEquals(1353, operation.performAction(123));
    }

    @Test
    void action_divideByA() {
        Operation operation = new Operation("[/7]");

        Assertions.assertEquals(16, operation.performAction(118));

        Assertions.assertEquals(2, operation.performAction(16));
    }

    @Test
    void action_displacementAB() {
        Operation operation = new Operation("[1->8]");

        Assertions.assertEquals(808, operation.performAction(101));

        operation = new Operation("[0->8]");

        Assertions.assertEquals(8, operation.performAction(0));
    }

    @Test
    void action_octal() {
        Operation operation = new Operation("[oct]");

        Assertions.assertEquals(173, operation.performAction(123));

        Assertions.assertEquals(255, operation.performAction(173));
    }

    @Test
    void action_bksp() {
        Operation operation = new Operation("[bksp]");

        Assertions.assertEquals(2, operation.performAction(26));

        Assertions.assertEquals(0, operation.performAction(2));
    }
}
