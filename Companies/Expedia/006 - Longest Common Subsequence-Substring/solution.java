class Solution {
    public int longestSubsequence(String x, String y) {
        int n = x.length();
        int m = y.length();

        // dp[i][j] = longest subsequence of x[0..i-1] that is a substring of y ending at j-1
        int[][] dp = new int[n + 1][m + 1];
        int best = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (x.charAt(i - 1) == y.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = dp[i - 1][j];
                }

                if (dp[i][j] > best) {
                    best = dp[i][j];
                }
            }
        }

        return best;
    }
}
