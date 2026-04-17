import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Leetcode104MaxDepthTest {
    private final Leetcode104_MaxDepth solution = new Leetcode104_MaxDepth();

    @Test
    void shouldReturnThreeForBalancedTree() {
        Integer[] input = {3, 9, 20, null, null, 15, 7};
        Leetcode104_MaxDepth.TreeNode root = solution.buildTree(input);

        int result = solution.maxDepth(root);

        assertEquals(3, result);
    }

    @Test
    void shouldReturnZeroForEmptyTree() {
        Leetcode104_MaxDepth.TreeNode root = solution.buildTree(new Integer[]{});

        int result = solution.maxDepth(root);

        assertEquals(0, result);
    }
}
