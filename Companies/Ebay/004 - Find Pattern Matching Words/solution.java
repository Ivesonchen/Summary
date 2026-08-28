import java.util.*;

class Solution {
    public List<String> findPatternMatchingWords(List<String> wordDict, String pattern) {
        List<String> result = new ArrayList<>();
        for (String word : wordDict) {
            if (matches(pattern, word)) {
                result.add(word);
            }
        }
        return result;
    }

    private boolean matches(String pattern, String word) {
        int p = pattern.length();
        int w = word.length();
        // dp[i][j] = true if pattern matches the word
        boolean[][] dp = new boolean[p + 1][w + 1];
        dp[0][0] = true;

        for (int i = 1; i <= p; i = i + 1) {
            char pc = pattern.charAt(i - 1);
            for (int j = 0; j <= w; j = j + 1) {
                if (pc == '.') {
                    dp[i][j] = j > 0 && (dp[i - 1][j - 1] || dp[i][j - 1]);
                } else if (pc == '?') {
                    dp[i][j] = j > 0 && dp[i - 1][j - 1];
                } else {
                    dp[i][j] = j > 0 && dp[i - 1][j - 1] && pc == word.charAt(j - 1);
                }
            }
        }

        return dp[p][w];
    }
}
