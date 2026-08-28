import java.util.Arrays;

class Solution {
    public int[] countMaxInSuffix(int[] nums, int[] query) {
        int n = nums.length;
        int[] maxCounts = new int[n];

        int currentMax = nums[n - 1];
        int currentCount = 1;
        maxCounts[n - 1] = 1;

        // Precompute each suffix's maximum occurrence count
        for (int i = n - 2; i >= 0; i = i - 1) {
            if (nums[i] > currentMax) {
                currentMax = nums[i];
                currentCount = 1;
            } else if (nums[i] == currentMax) {
                currentCount = currentCount + 1;
            }

            maxCounts[i] = currentCount;
        }

        int[] answer = new int[query.length];

        // Each query can now read the precomputed suffix count directly
        for (int i = 0; i < query.length; i = i + 1) {
            answer[i] = maxCounts[query[i]];
        }

        return answer;
    }
}
