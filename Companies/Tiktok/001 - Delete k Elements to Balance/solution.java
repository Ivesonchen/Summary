import java.util.*;
import java.math.*;

class Solution {
    public int findSmallestIndex(int[] nums, int k) {
        int n = nums.length;

        // Build prefix sums for even and odd indices
        long[] evenPref = new long[n + 1];
        long[] oddPref = new long[n + 1];

        for (int i = 0; i < n; i++) {
            evenPref[i + 1] = evenPref[i];
            oddPref[i + 1] = oddPref[i];

            if (i % 2 == 0) {
                evenPref[i + 1] += nums[i];
            } else {
                oddPref[i + 1] += nums[i];
            }
        }

        // Total sums
        long totalEven = evenPref[n];
        long totalOdd = oddPref[n];

        // Try each possible starting position for removal
        for (int start = 0; start <= n - k; start++) {
            int end = start + k - 1;

            // Before-removal sums
            long evenBefore = evenPref[start];
            long oddBefore = oddPref[start];

            // After-removal sums (suffix from end+1 to n-1)
            long evenSuffix = totalEven - evenPref[end + 1];
            long oddSuffix = totalOdd - oddPref[end + 1];

            // If k is odd, suffix elements flip parity
            if (k % 2 == 1) {
                long tmp = evenSuffix;
                evenSuffix = oddSuffix;
                oddSuffix = tmp;
            }

            // Combine before and after sums
            long finalEven = evenBefore + evenSuffix;
            long finalOdd = oddBefore + oddSuffix;

            if (finalEven == finalOdd) {
                return start;
            }
        }

        return -1;
    }
}
