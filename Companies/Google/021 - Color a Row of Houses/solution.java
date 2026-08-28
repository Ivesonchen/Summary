import java.util.*;
import java.math.*;

class Solution {
    public int countColorings(int n, int k, int firstColor, int lastColor) {
        if (n == 1) return firstColor == lastColor ? 1 : 0;
        if (n == 2) return firstColor == lastColor ? 0 : 1;

        int[] dp = new int[n];
        int total = k - 1;
        for (int i = 2; i < n; i++) {
            dp[i] = total - dp[i - 1];
            total *= (k - 1);
        }

        if (firstColor == lastColor) {
            return dp[n - 1];  // same color at both ends
        } else {
            return (total - dp[n - 1]) / (k - 1);  // different color at ends
        }
    }
}
