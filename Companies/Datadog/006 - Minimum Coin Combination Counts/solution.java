import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> minCoinCounts(List<Integer> coins, int target) {
        if (target == 0) {
            List<Integer> result = new ArrayList<>();
            for (int i = 0; i < coins.size(); i++) {
                result.add(0);
            }
            return result;
        }

        int maxVal = target + 1;
        int[] dp = new int[target + 1];
        int[] prev = new int[target + 1];

        Arrays.fill(dp, maxVal);
        Arrays.fill(prev, -1);

        dp[0] = 0;

        for (int amt = 1; amt <= target; amt++) {
            for (int idx = 0; idx < coins.size(); idx++) {
                int coin = coins.get(idx);
                if (amt >= coin) {
                    int prevAmt = amt - coin;
                    if (dp[prevAmt] + 1 < dp[amt]) {
                        dp[amt] = dp[prevAmt] + 1;
                        prev[amt] = idx;
                    }
                }
            }
        }

        if (dp[target] == maxVal) {
            return new ArrayList<>();
        }

        List<Integer> counts = new ArrayList<>();
        for (int i = 0; i < coins.size(); i++) {
            counts.add(0);
        }
        
        int cur = target;
        while (cur > 0) {
            int idx = prev[cur];
            counts.set(idx, counts.get(idx) + 1);
            cur = cur - coins.get(idx);
        }

        return counts;
    }
}
