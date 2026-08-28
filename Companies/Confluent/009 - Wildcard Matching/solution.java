import java.util.*;
import java.math.*;

class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();
        int i = 0, j = 0, starPos = -1, lastMatched = -1; // Tracks the position of the last '*' and the last match in s

        while (i < m) {
            if (j < n && s.charAt(i) == p.charAt(j)) {
                i++;
                j++;
            } else if (j < n && p.charAt(j) == '*') {
                // Found a '*' in the pattern; record its position and prepare for potential matches
                starPos = j;
                j++;
                lastMatched = i; // Record the current position in s
            } else if (starPos != -1) {
                // When a mismatch occurs but a previous '*' exists, backtrack
                // Treat '*' as matching one more character in s
                j = starPos + 1; // Reset pattern pointer to the position after '*'
                lastMatched++; // Expand the match range for '*'
                i = lastMatched; // Update s pointer to the expanded range
            } else {
                // No match and no previous '*', so return false
                return false;
            }
        }

        // Ensure remaining characters in the pattern are all '*'
        while (j < n && p.charAt(j) == '*') {
            j++;
        }

        // Pattern matches the string if we have processed all characters in the pattern
        return j == n;
    }
}
