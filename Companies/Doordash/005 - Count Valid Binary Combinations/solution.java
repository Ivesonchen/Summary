import java.util.*;
import java.math.*;

class Solution {
    public int countValidCombinations(String pattern, int[] arr) {
        Map<String, Integer> memo = new HashMap<>();
        return helper(pattern, arr, pattern.length() - 1, arr.length - 1, memo);
    }

    private int helper(String pattern, int[] arr, int patternIdx, int arrayIdx, Map<String, Integer> memo) {
        String key = createMemoKey(patternIdx, arrayIdx);
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        // Skip all '0's
        while (patternIdx >= 0 && pattern.charAt(patternIdx) == '0') {
            patternIdx--;
        }

        // Base case: if the pattern is fully processed
        if (patternIdx < 0) {
            int valid = (arrayIdx < 0) ? 1 : 0;
            memo.put(key, valid);
            return valid;
        }

        // Handle '1' in the pattern
        if (pattern.charAt(patternIdx) == '1') {
            if (arrayIdx < 0) {
                memo.put(key, 0);
                return 0;
            }

            int targetOne = arr[arrayIdx];
            if (canFormAllOneGroup(pattern, patternIdx, targetOne)) {
                int nextPatternIdx = patternIdx - targetOne - 1;
                int count = helper(pattern, arr, nextPatternIdx, arrayIdx - 1, memo);
                memo.put(key, count);
                return count;
            }

            memo.put(key, 0);
            return 0;
        }

        // Handle '?' in the pattern by trying both '1' and '0'
        int count = 0;

        // Treat '?' as '1'
        if (arrayIdx >= 0) {
            int targetOne = arr[arrayIdx];
            if (canFormAllOneGroup(pattern, patternIdx - 1, targetOne - 1)) {
                int nextPatternIdx = patternIdx - targetOne - 1;
                count += helper(pattern, arr, nextPatternIdx, arrayIdx - 1, memo);
            }
        }

        // Treat '?' as '0'
        count += helper(pattern, arr, patternIdx - 1, arrayIdx, memo);

        memo.put(key, count);
        return count;
    }

    private String createMemoKey(int patternIdx, int arrayIdx) {
        return patternIdx + "_" + arrayIdx;
    }

    // Helper method to check if a group of '1's can be formed
    private boolean canFormAllOneGroup(String pattern, int startIdx, int requiredOne) {
        int countOne = 0;
        while (startIdx >= 0 && countOne < requiredOne) {
            if (pattern.charAt(startIdx) == '0') {
                return false;
            }
            countOne++;
            startIdx--;
        }

        if (countOne < requiredOne) {
            return false;
        }

        if (startIdx >= 0 && pattern.charAt(startIdx) == '1') {
            return false;
        }
        return true;
    }
}
