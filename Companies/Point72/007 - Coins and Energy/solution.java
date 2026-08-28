import java.util.*;

class Solution {
    public int getRich(int initialEnergy, int[] energy, int[] coins) {
        int n = energy.length;
        int startEnergy = Math.min(initialEnergy, n);

        int[] next = new int[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            int[] curr = new int[n + 1];

            for (int e = 0; e <= n; e++) {
                int afterEnergy = Math.min(e + energy[i], n);

                int takeEnergy = 0;
                if (i < n - 1 && afterEnergy >= 1) {
                    takeEnergy = next[afterEnergy - 1];
                }

                int takeCoins = coins[i];
                if (i < n - 1 && e >= 1) {
                    takeCoins = coins[i] + next[e - 1];
                }

                curr[e] = Math.max(takeEnergy, takeCoins);
            }

            next = curr;
        }

        return next[startEnergy];
    }
}
