public class mianjing1 {
    private static final String DIGITS = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int BASE = 62;

    public String addBase62(String left, String right) {
        validate(left);
        validate(right);

        StringBuilder builder = new StringBuilder();
        int carry = 0;
        int i = left.length() - 1;
        int j = right.length() - 1;

        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) {
                sum += toValue(left.charAt(i--));
            }
            if (j >= 0) {
                sum += toValue(right.charAt(j--));
            }
            builder.append(toChar(sum % BASE));
            carry = sum / BASE;
        }

        return builder.reverse().toString();
    }

    public String subtractBase62(String left, String right) {
        validate(left);
        validate(right);

        int comparison = compare(left, right);
        if (comparison == 0) {
            return "0";
        }

        boolean negative = comparison < 0;
        String larger = negative ? right : left;
        String smaller = negative ? left : right;

        StringBuilder builder = new StringBuilder();
        int borrow = 0;
        int i = larger.length() - 1;
        int j = smaller.length() - 1;

        while (i >= 0) {
            int diff = toValue(larger.charAt(i--)) - borrow;
            if (j >= 0) {
                diff -= toValue(smaller.charAt(j--));
            }
            if (diff < 0) {
                diff += BASE;
                borrow = 1;
            } else {
                borrow = 0;
            }
            builder.append(toChar(diff));
        }

        String result = trimLeadingZeros(builder.reverse().toString());
        return negative ? "-" + result : result;
    }

    public String sum(String left, String right) {
        return addBase62(left, right);
    }

    private void validate(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("input must not be null or empty");
        }
        for (int i = 0; i < value.length(); i++) {
            toValue(value.charAt(i));
        }
    }

    private int compare(String left, String right) {
        String normalizedLeft = trimLeadingZeros(left);
        String normalizedRight = trimLeadingZeros(right);
        if (normalizedLeft.length() != normalizedRight.length()) {
            return Integer.compare(normalizedLeft.length(), normalizedRight.length());
        }
        for (int i = 0; i < normalizedLeft.length(); i++) {
            int diff = toValue(normalizedLeft.charAt(i)) - toValue(normalizedRight.charAt(i));
            if (diff != 0) {
                return diff;
            }
        }
        return 0;
    }

    private String trimLeadingZeros(String value) {
        int index = 0;
        while (index < value.length() - 1 && value.charAt(index) == '0') {
            index++;
        }
        return value.substring(index);
    }

    private int toValue(char ch) {
        int index = DIGITS.indexOf(ch);
        if (index < 0) {
            throw new IllegalArgumentException("invalid base62 char: " + ch);
        }
        return index;
    }

    private char toChar(int value) {
        return DIGITS.charAt(value);
    }
}
