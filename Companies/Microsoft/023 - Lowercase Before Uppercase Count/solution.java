import java.util.*;
import java.math.*;

class Solution {
    int[] earliestUpper = new int[26];
    int[] latestLower = new int[26];

    public int countValidChars(String s) {
        for (int i = 0; i < 26; i++) {
            earliestUpper[i] = -1;
            latestLower[i] = -1;
        }

        // Collect the earliest uppercase and latest lowercase positions
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLowerCase(ch)) {
                int idx = ch - 'a';
                latestLower[idx] = i;
            }
            else if (Character.isUpperCase(ch)) {
                int idx = ch - 'A';
                if (earliestUpper[idx] == -1) {
                    earliestUpper[idx] = i;
                }
            }
        }

        int count = 0;
        for (int i = 0; i < 26; i++) {
            // Skip if letter not encountered at all
            if (earliestUpper[i] == -1 && latestLower[i] == -1) {
                continue;
            }
            // If letter only has uppercase or only has lowercase, it's automatically valid
            if (earliestUpper[i] == -1 || latestLower[i] == -1) {
                count++;
            }
            else {
                // If the latest lowercase index is before the earliest uppercase index, valid
                if (latestLower[i] < earliestUpper[i]) {
                    count++;
                }
            }
        }
        return count;

     }
}
