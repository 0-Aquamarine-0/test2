import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

public class mianjing1_2 {
    private static final int BASE = 62;
    private static final HashMap<Integer, Character> VALUE_TO_CHAR = new HashMap<>();
    private static final HashMap<Character, Integer> CHAR_TO_VALUE = new HashMap<>();

    static {
        String digits = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        for (int i = 0; i < digits.length(); i++) {
            char ch = digits.charAt(i);
            VALUE_TO_CHAR.put(i, ch);
            CHAR_TO_VALUE.put(ch, i);
        }
    }

    public String add(String left, String right) {
        BigInteger leftValue = base62ToBase10(left);
        BigInteger rightValue = base62ToBase10(right);
        return base10ToBase62(leftValue.add(rightValue));
    }

    public String base10ToBase62(BigInteger value) {
        if (value == null) {
            throw new IllegalArgumentException("value must not be null");
        }
        if (value.equals(BigInteger.ZERO)) {
            return "0";
        }

        StringBuilder builder = new StringBuilder();
        BigInteger base = BigInteger.valueOf(BASE);
        BigInteger current = value;

        while (current.compareTo(BigInteger.ZERO) > 0) {
            BigInteger[] result = current.divideAndRemainder(base);
            builder.append(VALUE_TO_CHAR.get(result[1].intValue()));
            current = result[0];
        }

        return builder.reverse().toString();
    }

    public BigInteger base62ToBase10(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("value must not be null or empty");
        }

        BigInteger result = BigInteger.ZERO;
        BigInteger multiplier = BigInteger.ONE;
        BigInteger base = BigInteger.valueOf(BASE);

        for (int i = value.length() - 1; i >= 0; i--) {
            char ch = value.charAt(i);
            Integer currentValue = CHAR_TO_VALUE.get(ch);
            if (currentValue == null) {
                throw new IllegalArgumentException("invalid base62 char: " + ch);
            }
            result = result.add(multiplier.multiply(BigInteger.valueOf(currentValue)));
            multiplier = multiplier.multiply(base);
        }

        return result;
    }
}
