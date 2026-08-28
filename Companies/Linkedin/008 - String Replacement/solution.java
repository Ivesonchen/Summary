import java.util.*;
import java.math.*;

class Solution {
    public String replace(String source, String target, String replacement) {
        if (source == null || target == null || replacement == null || target.length() == 0) {
            return source;
        }

        // Find all occurrences of target in source using KMP
        List<Integer> occurrences = kmpSearch(source, target);

        // Build result string
        StringBuilder result = new StringBuilder();
        int sourceIndex = 0;

        for (int occurrence : occurrences) {
            // Add characters from sourceIndex to occurrence
            while (sourceIndex < occurrence) {
                result.append(source.charAt(sourceIndex));
                sourceIndex++;
            }

            // Add replacement string
            result.append(replacement);
            sourceIndex += target.length(); // Skip the matched target
        }

        // Add remaining characters after last occurrence
        while (sourceIndex < source.length()) {
            result.append(source.charAt(sourceIndex));
            sourceIndex++;
        }

        return result.toString();
    }

    // KMP algorithm to find all occurrences of pattern in text
    private List<Integer> kmpSearch(String text, String pattern) {
        List<Integer> occurrences = new ArrayList<>();

        if (pattern.length() == 0) {
            return occurrences;
        }

        // Build KMP failure function (longest proper prefix that is also suffix)
        int[] lps = buildLPS(pattern);

        int i = 0; // index for text
        int j = 0; // index for pattern

        while (i < text.length()) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            if (j == pattern.length()) {
                // Found a match
                occurrences.add(i - j);
                j = 0; // Reset to start of pattern for non-overlapping matches
            } else if (i < text.length() && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return occurrences;
    }

    // Build Longest Proper Prefix that is also Suffix (LPS) array
    private int[] buildLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        lps[0] = 0; // LPS of first character is always 0

        int len = 0; // length of previous longest prefix suffix
        int i = 1;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }
}
