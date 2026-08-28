import java.util.*;
import java.math.*;

class Solution {
    public String maximizeNumberWithKSwaps(String s, int k) {
        int nonFiveCount = 0;
        for (char c : s.toCharArray()) {
            if (c != '5') {
                nonFiveCount++;
            }
        }

        if (k > nonFiveCount) {
            return "";
        }

        char[] sChars = s.toCharArray();
        int n = sChars.length;

        // Greedily change digits less than '5' from left to right
        for (int i = 0; i < n && k > 0; i++) {
            if (sChars[i] < '5') {
                sChars[i] = '5';
                k--;
            }
        }

        // If K moves are still left, change digits greater than '5' from right to left
        if (k > 0) {
            for (int i = n - 1; i >= 0 && k > 0; i--) {
                if (sChars[i] > '5') {
                    sChars[i] = '5';
                    k--;
                }
            }
        }

        return new String(sChars);
    }
}
