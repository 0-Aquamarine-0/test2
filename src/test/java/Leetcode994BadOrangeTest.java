import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Leetcode994BadOrangeTest {
    @Test
    void shouldReturnFourWhenAllFreshOrangesCanRot() {
        int[][] grid = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};

        int result = Leetcode994_BadOrange.badOrange(copyGrid(grid));

        assertEquals(4, result);
    }

    @Test
    void shouldReturnMinusOneWhenFreshOrangeIsIsolated() {
        int[][] grid = {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}};

        int result = Leetcode994_BadOrange.badOrange(copyGrid(grid));

        assertEquals(-1, result);
    }

    @Test
    void shouldReturnZeroWhenThereAreNoFreshOranges() {
        int[][] grid = {{0, 2}};

        int result = Leetcode994_BadOrange.badOrange(copyGrid(grid));

        assertEquals(0, result);
    }

    @Test
    void shouldPrintResultForDebugging() {
        int[][] grid = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};

        int result = Leetcode994_BadOrange.badOrange(copyGrid(grid));

        System.out.println("grid = " + Arrays.deepToString(grid));
        System.out.println("result = " + result);
    }

    private int[][] copyGrid(int[][] grid) {
        int[][] copy = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            copy[i] = grid[i].clone();
        }
        return copy;
    }
}
