import java.util.*;
import java.math.*;

class Solution {
    public boolean findSubsetSum(int[] nums, int k) {
        Map<String, Boolean> memo = new HashMap<>();
        return helper(0, nums, k, memo);
    }

    private boolean helper(int index, int[] nums, int k, Map<String, Boolean> memo) {
        // Create a unique key for memoization
        String key = k + ":" + index;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        // Base case: if k is 0, we found a subset
        if (k == 0) {
            return true;
        }

        // If we reach the end of the list or k becomes negative, return false
        if (index == nums.length || k < 0) {
            return false;
        }

        // Include the current element in the subset
        if (helper(index + 1, nums, k - nums[index], memo)) {
            memo.put(key, true);
            return true;
        }

        // Exclude the current element from the subset
        if (helper(index + 1, nums, k, memo)) {
            memo.put(key, true);
            return true;
        }

        // Store the result in the memoization map
        memo.put(key, false);
        return false;
    }
}
