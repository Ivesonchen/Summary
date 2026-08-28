import java.util.*;
import java.math.*;


class Solution {
    public int[] maxLevelsPassed(int[] layers, int[] energy, int K) {
        int n = layers.length;

        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + layers[i];
        }

        // starting from i with virtual power K + prefix[i]
        long[] barrier = new long[n];
        for (int j = 0; j < n; j++) {
            barrier[j] = energy[j] + prefix[j + 1];
        }

        int[] result = new int[n];
        int right = 0;

        for (int i = 0; i < n; i++) {
            long myPower = K + prefix[i];

            if (right < i) {
                right = i;
            }

            // right never decreases across iterations
            while (right < n && myPower >= barrier[right]) {
                right++;
            }

            result[i] = right - i;
        }

        return result;
    }
}
