import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class mianjing1Test {
    private final mianjing1 solution = new mianjing1();

    @Test
    void shouldReturnCarryResultForBase62Addition() {
        String result = solution.sum("Z", "1");

        assertEquals("10", result);
    }

    @Test
    void shouldReturnExpectedResultForBase62Addition() {
        String result = solution.sum("1z", "Z");

        assertEquals("2y", result);
    }

    @Test
    void shouldReturnExpectedResultForBase62Subtraction() {
        String result = solution.subtractBase62("10", "1");

        assertEquals("Z", result);
    }
}
