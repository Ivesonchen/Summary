import java.util.*;
import java.math.*;

class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        if (n == 0)
            return 0;
        if (k >= n)
            return n;

        int[] doubled = new int[2 * n];
        for (int i = 0; i < n; i++) {
            doubled[i] = nums[i];
            doubled[i + n] = nums[i];
        }

        // Use sliding window on doubled array
        int maxLen = 0;
        int left = 0;
        int zeros = 0;

        for (int right = 0; right < doubled.length; right++) {
            // Expand window by including right element
            if (doubled[right] == 0) {
                zeros++;
            }

            // Contract window while we have too many zeros
            while (zeros > k) {
                if (doubled[left] == 0) {
                    zeros--;
                }
                left++;
            }

            // Update max length, but cap at original array length
            int currentLen = right - left + 1;
            if (currentLen <= n) {
                maxLen = Math.max(maxLen, currentLen);
            }
        }

        return maxLen;
    }
}
