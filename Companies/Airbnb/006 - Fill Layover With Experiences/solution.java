import java.util.*;

class Solution {

    public int fillLayover(double[] experiences, double totalHours) {
        int target = (int) Math.round(totalHours * 10);
        int[] dp = new int[target + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int t = 1; t <= target; t++) {
            for (double exp : experiences) {
                int units = (int) Math.round(exp * 10);
                if (t >= units && dp[t - units] != Integer.MAX_VALUE) {
                    dp[t] = Math.min(dp[t], dp[t - units] + 1);
                }
            }
        }

        return dp[target] == Integer.MAX_VALUE ? 0 : dp[target];
    }
}
