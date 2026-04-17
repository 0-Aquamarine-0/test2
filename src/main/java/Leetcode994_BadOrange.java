import java.util.ArrayList;
import java.util.List;

public class Leetcode994_BadOrange {
    public static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

    public static int badOrange(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        List<int[]> badList = new ArrayList<>();
        int fresh = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    badList.add(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        int time = 0;
        while (!badList.isEmpty() && fresh > 0) {
            time++;
            List<int[]> temp = badList;
            badList = new ArrayList<>();
            for (int[] orange : temp) {
                for (int[] dir : DIRECTIONS) {
                    int i = orange[0] + dir[0];
                    int j = orange[1] + dir[1];
                    if (i >= 0 && i < m && j >= 0 && j < n && grid[i][j] == 1) {
                        grid[i][j] = 2;
                        badList.add(new int[]{i, j});
                        fresh--;
                    }
                }
            }
        }
        return fresh > 0 ? -1 : time;
    }
}
