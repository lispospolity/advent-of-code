package day_5;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class OperationBuildTests {

    @Test
    void build_appendA() {
        Operation operation = new Operation("[1]");

        Assertions.assertDoesNotThrow(() -> operation.performAction(0));
    }

    @Test
    void build_timesA() {
        Operation operation = new Operation("[*1]");

        Assertions.assertDoesNotThrow(() -> operation.performAction(0));
    }

    @Test
    void build_divideByA() {
        Operation operation = new Operation("[/1]");

        Assertions.assertDoesNotThrow(() -> operation.performAction(0));
    }

    @Test
    void build_displacementAB() {
        Operation operation = new Operation("[2->1]");

        Assertions.assertDoesNotThrow(() -> operation.performAction(0));
    }

    @Test
    void build_octal() {
        Operation operation = new Operation("[oct]");

        Assertions.assertDoesNotThrow(() -> operation.performAction(0));
    }

    @Test
    void build_bksp() {
        Operation operation = new Operation("[bksp]");

        Assertions.assertDoesNotThrow(() -> operation.performAction(0));
    }
}
