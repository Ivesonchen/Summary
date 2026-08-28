import java.util.*;
import java.math.*;

class Solution {
    public boolean subsetSum(List<Integer> nums, int target) {
        boolean[] dpArray = new boolean[target + 1];
        dpArray[0] = true;

        for (int currentNum : nums) {
            // Iterate backwards to use each number at most once
            for (int currentSum = target; currentSum >= currentNum; currentSum--) {
                dpArray[currentSum] = dpArray[currentSum] || dpArray[currentSum - currentNum];
            }
        }
        
        return dpArray[target];
    }
}
