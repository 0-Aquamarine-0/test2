import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Leetcode11MaxWaterTest {
    private final Leetcode11_MaxWater solution = new Leetcode11_MaxWater();

    @Test
    void shouldReturnExpectedResult() {
        int[] nums = {1,8,6,2,5,4,8,3,7};
        int expected = 49;

        int result = solution.maxWater(nums);

        System.out.println("nums = " + Arrays.toString(nums));
        System.out.println("result = " + result);
        assertEquals(expected, result);
    }

    @Test
    void shouldPrintForDebuggingOnly() {
        int[] nums = {1, 2, 3};

        int result = solution.maxWater(nums);

        System.out.println("nums = " + Arrays.toString(nums));
        System.out.println("result = " + result);
    }
}
