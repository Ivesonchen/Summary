import java.util.*;
import java.math.*;

class Solution {
    public String mergeStrings(String str1, String str2) {
        int n = str1.length(), m = str2.length();
        int minLen = Math.min(n, m);
        int overlap = 0;

        for (int len = minLen; len > 0; len--) {
            boolean match = true;

            // Compare str1’s suffix of length len with str2’s prefix of length len
            for (int i = 0; i < len; i++) {
                if (str1.charAt(n - len + i) != str2.charAt(i)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                overlap = len;
                break;
            }
        }

        return str1 + str2.substring(overlap);
    }
}
