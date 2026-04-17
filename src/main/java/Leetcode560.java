import java.util.HashMap;
import java.util.Map;

public class Leetcode560 {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> sumMap = new HashMap<>();
        int preSum = 0;
        int count = 0;
        sumMap.put(0,1);
        for(int i = 0; i < nums.length; i++){
            preSum += nums[i];
            if(sumMap.containsKey(preSum - k)){
                count += sumMap.get(preSum - k);
            }
            sumMap.put(preSum, sumMap.getOrDefault(preSum,0) + 1);
        }
        return count;
    }
}
