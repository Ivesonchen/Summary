import java.util.*;

class Solution {
    public int findMinimalCoins(int[] coins, int max) {
        if (coins == null || coins.length == 0 || max < 1) {
            return -1;
        }

        Arrays.sort(coins);
        if (coins[0] != 1) {
            return -1;
        }

        // Greedy coverage
        int covered = 0;
        int totalCoins = 0;
        while (covered < max) {
            int need = covered + 1;
            int val = largestCoinAtMost(coins, need);
            covered += val;
            totalCoins++;
        }
        return totalCoins;
    }

    private int largestCoinAtMost(int[] coins, int target) {
        int lo = 0, hi = coins.length - 1;
        int ans = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (coins[mid] <= target) {
                ans = coins[mid];
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return ans;
    }
}
