package day_2;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum Color {
    RED('r'), ORANGE('o'), YELLOW('y'), GREEN('g'), BLUE('b'), VIOLET('v'),
    UNKNOWN('?');

    private final char code;

    private static final Map<Character, Color> colorByCode =
            Arrays.stream(values()).collect(Collectors.toMap(m -> m.code, m -> m));

    private final static int amount = 6;

    Color(Character code) {
        this.code = code;
    }

    public char getCode() {
        return code;
    }

    public static Color getByCode(char code) {
        Color color = colorByCode.get(code);
        return color == null ? UNKNOWN : color;
    }

    public static int getAmount() {
        return amount;
    }
}