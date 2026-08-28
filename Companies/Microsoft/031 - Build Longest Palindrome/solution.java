import java.util.*;
import java.math.*;

public class Solution {
    private int maxLen = 0;

    public int longestPalindromeLength(String[] words) {
        int n = words.length;
        boolean[] used = new boolean[n];
        StringBuilder sb = new StringBuilder();

        // Precompute total length to enable a simple pruning bound.
        int totalLen = 0;
        int[] lens = new int[n];
        for (int i = 0; i < n; i++) {
            lens[i] = words[i].length();
            totalLen += lens[i];
        }

        dfs(words, lens, used, sb, totalLen);
        return maxLen;
    }

    private void dfs(String[] words, int[] lens, boolean[] used, StringBuilder sb, int remainingLen) {

        int curLen = sb.length();

        // Prune if even using all remaining characters can't beat the best
        if (curLen + remainingLen <= maxLen) {
            return;
        }

        if (isPalindrome(sb)) {
            if (curLen > maxLen)
                maxLen = curLen;
        }

        for (int i = 0; i < words.length; i++) {
            if (!used[i]) {
                used[i] = true;
                int oldLen = sb.length();
                sb.append(words[i]);

                dfs(words, lens, used, sb, remainingLen - lens[i]);

                // backtrack
                sb.setLength(oldLen);
                used[i] = false;
            }
        }
    }

    private boolean isPalindrome(CharSequence s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r))
                return false;
            l++;
            r--;
        }
        return true;
    }
}
