public class Leetcode11_MaxWater {
    public int maxWater(int[] nums) {
        int i = 0;
        int j = nums.length - 1;
        int max = 0;
        while(i < j){
            int minHeight = Math.min(nums[i], nums[j]);
            max = Math.max(max, minHeight * (j - 1));
            while(i < j && nums[i] <= minHeight){
                i++; //左侧没碰到高的就一直移动
            }
            while(i < j && nums[j] <= minHeight){
                j--;
            }
        }
        return max;
    }
}
