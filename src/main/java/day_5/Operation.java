package day_5;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Operation {
    private enum Type{APPEND_A, TIMES_A, DIVIDE_BY_A, AB_DISPLACEMENT, OCTAL, BKSP}

    private final String initialValue;

    private Type type;
    private int valueA;
    private int valueB;

    public Operation(String initialValue) {
        this.initialValue = initialValue;

        build(initialValue);

        if (type == null) throw new IllegalArgumentException("Unexpected value: " + initialValue);
    }

    private void build(String initialValue) {
        Pattern patternXA = Pattern.compile("\\[(.?)(\\d+)]");

        Matcher matcherXA = patternXA.matcher(initialValue);

        if (matcherXA.matches()) {
            String operator = matcherXA.group(1);
            valueA = Integer.parseInt(matcherXA.group(2));

            switch (operator) {
                case "" -> type = Type.APPEND_A;
                case "/" -> type = Type.DIVIDE_BY_A;
                case "*" -> type = Type.TIMES_A;
            }

            return;
        }

        Pattern patternDisplacement = Pattern.compile("\\[(\\d+)->(\\d+)]");

        Matcher matcherDisplacement = patternDisplacement.matcher(initialValue);

        if (matcherDisplacement.matches()) {
            type = Type.AB_DISPLACEMENT;

            valueA = Integer.parseInt(matcherDisplacement.group(1));
            valueB = Integer.parseInt(matcherDisplacement.group(2));

            return;
        }

        Pattern patternPureString = Pattern.compile("\\[(.+)]");

        Matcher matcherPureString = patternPureString.matcher(initialValue);

        if (matcherPureString.matches()) {
            String operator = matcherPureString.group(1);

            switch (operator) {
                case "oct" -> type = Type.OCTAL;
                case "bksp" -> type = Type.BKSP;
            }
        }
    }

    public int performAction(int main) {
        if (type == null) throw new IllegalArgumentException("Unassigned type: " + type + ". how.");

        switch (type) {
            case APPEND_A -> {
                return performA(main);
            }
            case TIMES_A -> {
                return performTimesA(main);
            }
            case DIVIDE_BY_A -> {
                return performDivideByA(main);
            }
            case AB_DISPLACEMENT -> {
                return performDisplacementAB(main);
            }
            case OCTAL -> {
                return performOctal(main);
            }
            case BKSP -> {
                return performBksp(main);
            }
            default -> throw new IllegalArgumentException("Unexpected/unassigned type: " + type + ". how.");
        }
    }

    private int performA(int main) {
        if (main == 0) return valueA;

        int result = main * 10 + valueA;

        return result <= 9999 ? result : main;
    }

    private int performTimesA(int main) {
        int result = main * valueA;

        return result <= 9999 ? result : main;
    }

    /**
     * return of this value can be main / num because the value will never be below 0, so integer division truncating toward zero is fine
     */
    private int performDivideByA(int main) {
        return main / valueA;
    }

    private int performDisplacementAB(int main) {
        String mainString = Integer.toString(main);

        String replacedMain = mainString.replace(Integer.toString(valueA), Integer.toString(valueB));

        int result = Integer.parseInt(replacedMain);

        return result <= 9999 ? result : main;
    }

    /**
     * assuming it cant be less than 0 my condition main >= 1 is fine
     */
    private int performOctal(int main) {
        if (main == 0) return main;
        int original = main;

        StringBuilder reversedOctalStringBld = new StringBuilder();

        while (main >= 1) {
            int remainder = main % 8;
            main /= 8;
            reversedOctalStringBld.append(remainder);
        }

        String octalString = reversedOctalStringBld.reverse().toString();

        int result = Integer.parseInt(octalString);

        return result <= 9999 ? result : original;
    }

    /**
     * using the truncate towards 0 behavior, I don't need to subtract the modulo of 10 from the main before dividing
     */
    private int performBksp(int main) {
        return main / 10;
    }


    @Override
    public String toString() {
        switch (type) {
            case APPEND_A, TIMES_A, DIVIDE_BY_A -> {
                return "Operation{" +
                        "type=" + type +
                        ", valueA=" + valueA +
                        '}';
            }
            case AB_DISPLACEMENT -> {
                return "Operation{" +
                        "type=" + type +
                        ", valueA=" + valueA +
                        ", valueB=" + valueB +
                        '}';
            }
            default -> {
                return "Operation{" +
                        "type=" + type +
                        '}';
            }
        }
    }
}