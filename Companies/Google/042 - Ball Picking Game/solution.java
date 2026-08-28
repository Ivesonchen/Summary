import java.util.Arrays;

class Solution {
    public int maxDifference(int[] nums) {
        int n = nums.length;
        // Initialize memoization array with a special value indicating unprocessed states
        int[] memo = new int[n];
        Arrays.fill(memo, Integer.MIN_VALUE);
        
        return dp(nums, 0, memo);
    }

    private int dp(int[] nums, int i, int[] memo) {
        // Base case: no more balls to pick
        if (i >= nums.length) {
            return 0;
        }

        // If already computed, return the stored value
        if (memo[i] != Integer.MIN_VALUE) {
            return memo[i];
        }

        // Initialize the maximum difference for the current player
        int maxDiff = Integer.MIN_VALUE;

        // Option 1: Pick one ball
        if (i < nums.length) {
            int pickOne = nums[i] - dp(nums, i + 1, memo);
            maxDiff = Math.max(maxDiff, pickOne);
        }

        // Option 2: Pick two balls
        if (i + 1 < nums.length) {
            int pickTwo = nums[i] + nums[i + 1] - dp(nums, i + 2, memo);
            maxDiff = Math.max(maxDiff, pickTwo);
        }

        // Store the computed value in memoization array
        memo[i] = maxDiff;
        return maxDiff;
    }
}
