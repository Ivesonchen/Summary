import java.util.*;
import java.math.*;

class Solution {
    public int longestSemiAlternatingSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int maxLength = 0;
        int left = 0, right = 0;

        while (right < s.length()) {
            right++;
            if (right - left > 2 && s.charAt(right - 1) == s.charAt(right - 2)
                    && s.charAt(right - 1) == s.charAt(right - 3)) {
                left = right - 2;
            }
            maxLength = Math.max(maxLength, right - left);
        }

        return maxLength;
    }
}
