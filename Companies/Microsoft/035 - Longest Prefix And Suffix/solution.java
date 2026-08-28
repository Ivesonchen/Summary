import java.util.*;
import java.math.*;

class Solution {
    public int computePrefixSuffix(String s) {
        int m = s.length(); 
        int[] lps = new int[m]; 
        int length = 0;
        int i = 1;

        // Traverse the string to compute the longest prefix suffix values
        while (i < m) {
            // If the current character matches the next character in the prefix
            if (s.charAt(i) == s.charAt(length)) {
                length++; 
                lps[i] = length; // Store the match length in the lps array
                i++;
            } else {
                // If there is no match and the match length is not zero
                if (length != 0) {
                    length = lps[length - 1]; // Fall back to the previous match position
                } else {
                    // If the match length is zero, no prefix suffix match exists
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps[m - 1];
     }
}
