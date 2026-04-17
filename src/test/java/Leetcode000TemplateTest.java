import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Leetcode000TemplateTest {
    private final Leetcode000_Template solution = new Leetcode000_Template();

    @Test
    void shouldReturnExpectedResult() {
        int[] nums = {1, 2, 3};
        int expected = 0;

        int result = solution.solve(nums);

        System.out.println("nums = " + Arrays.toString(nums));
        System.out.println("result = " + result);
        assertEquals(expected, result);
    }

    @Test
    void shouldPrintForDebuggingOnly() {
        int[] nums = {1, 2, 3};

        int result = solution.solve(nums);

        System.out.println("nums = " + Arrays.toString(nums));
        System.out.println("result = " + result);
    }
}
