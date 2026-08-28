import java.util.*;
import java.math.*;

class Solution {
    public int[] findMinAbsDiffPair(int[] A, int[] B) {
        int i = 0, j = 0;
        int minDiff = Integer.MAX_VALUE;
        int[] result = new int[2];

        // Use two pointers to find minimum absolute difference
        while (i < A.length && j < B.length) {
            int diff = Math.abs(A[i] - B[j]);

            // Update result if we found a smaller difference, or if we have the same difference but need to apply tie breaker rules
            if (diff < minDiff || (diff == minDiff && (A[i] < result[0] || (A[i] == result[0] && B[j] < result[1])))) {
                minDiff = diff;
                result[0] = A[i];
                result[1] = B[j];
            }

            // Move pointer for smaller element to potentially reduce difference
            if (A[i] < B[j]) {
                i++;
            } else {
                j++;
            }
        }

        return result;
    }
}
