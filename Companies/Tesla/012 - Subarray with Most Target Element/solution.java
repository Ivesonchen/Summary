import java.util.*;
import java.math.*;

class Solution {
    public int findBestStartingIndex(int[] nums, int targetIndex, int windowSize) {
        int n = nums.length;
        int target = nums[targetIndex];
        int count = 0;

        // Count target in the first window
        for (int i = 0; i < windowSize; i++) {
            if (nums[i] == target)
                count++;
        }

        int maxCount = count;
        int bestIdx = 0;

        // Slide the window
        for (int i = 1; i <= n - windowSize; i++) {
            if (nums[i - 1] == target)
                count--;
            if (nums[i + windowSize - 1] == target)
                count++;
            if (count > maxCount) {
                maxCount = count;
                bestIdx = i;
            }
        }
        return bestIdx;
    }
}
