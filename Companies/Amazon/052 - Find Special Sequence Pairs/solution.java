import java.util.*;
import java.math.*;

class Solution {
public boolean[] getSequence(String[][] dnaPairs) {
        boolean[] results = new boolean[dnaPairs.length];

        for (int index = 0; index < dnaPairs.length; index++) {
            String s = dnaPairs[index][0];
            String t = dnaPairs[index][1];

            // Frequency arrays for 'a' to 'z'
            int[] freqS = new int[26];
            int[] freqT = new int[26];

            for (char c : s.toCharArray()) {
                freqS[c - 'a']++;
            }
            for (char c : t.toCharArray()) {
                freqT[c - 'a']++;
            }

            // Compute differences
            int[] diff = new int[26];
            int mismatchCount = 0;
            for (int i = 0; i < 26; i++) {
                diff[i] = freqS[i] - freqT[i];
                if (diff[i] != 0) mismatchCount++;
            }

            // Decide based on number of mismatched characters
            if (mismatchCount == 0) {
                // Already anagrams
                results[index] = true;
            } else if (mismatchCount == 1) {
                // One mismatch character - always fixable
                results[index] = true;
            } else if (mismatchCount == 2) {
                // Identify the two mismatched chars
                int[] mismatches = new int[2];
                int k = 0;
                for (int i = 0; i < 26; i++) {
                    if (diff[i] != 0) {
                        mismatches[k++] = diff[i];
                        if (k == 2) break;
                    }
                }
                // They must have opposite signs to be fixable
                results[index] = (mismatches[0] > 0 && mismatches[1] < 0)
                        || (mismatches[0] < 0 && mismatches[1] > 0);
            } else {
                // More than 2 mismatches => not fixable
                results[index] = false;
            }
        }

        return results;
    }
}
