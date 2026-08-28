import java.util.*;

class Solution {
    public int getMaximumScore(int[] stockPrice) {
        int n = stockPrice.length;
        int[] keys = new int[n];

        for (int i = 0; i < n; i++) {
            keys[i] = stockPrice[i] + i;
        }

        // Coordinate compress key values.
        int[] sorted = keys.clone();
        Arrays.sort(sorted);

        int unique = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[unique++] = sorted[i];
            }
        }

        int[] uniqueKeys = Arrays.copyOf(sorted, unique);

        // Stores the best DP value for each compressed key prefix.
        int[] bit = new int[unique + 1];
        int ans = 0;

        for (int i = 0; i < n; i++) {
            int compressedKey = Arrays.binarySearch(uniqueKeys, keys[i]) + 1;
            int bestPrev = query(bit, compressedKey);
            int dp = bestPrev + stockPrice[i];

            update(bit, compressedKey, dp);
            ans = Math.max(ans, dp);
        }

        return ans;
    }

    private int query(int[] bit, int index) {
        int best = 0;

        while (index > 0) {
            best = Math.max(best, bit[index]);
            index -= index & -index;
        }

        return best;
    }

    private void update(int[] bit, int index, int value) {
        while (index < bit.length) {
            bit[index] = Math.max(bit[index], value);
            index += index & -index;
        }
    }
}
