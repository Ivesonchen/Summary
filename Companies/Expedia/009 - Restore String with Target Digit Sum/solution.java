import java.util.*;

class Solution {
    public List<String> restoreString(String pattern, int targetSum, int maxVal) {
        List<String> result = new ArrayList<>();
        char[] chars = pattern.toCharArray();
        List<Integer> wildPositions = new ArrayList<>();
        int fixedSum = 0;

        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '?') {
                wildPositions.add(i);
            } else {
                fixedSum = fixedSum + (chars[i] - '0');
            }
        }

        int remaining = targetSum - fixedSum;
        if (remaining < 0) {
            return result;
        }
        if (remaining > wildPositions.size() * maxVal) {
            return result;
        }

        backtrack(chars, wildPositions, 0, remaining, maxVal, result);
        return result;
    }

    private void backtrack(char[] chars, List<Integer> positions, int idx, int remaining, int maxVal, List<String> result) {
        if (idx == positions.size()) {
            if (remaining == 0) {
                result.add(new String(chars));
            }
            return;
        }

        int slotsLeft = positions.size() - idx - 1;
        for (int d = 0; d <= maxVal; d++) {
            int newRemaining = remaining - d;
            if (newRemaining < 0) {
                break;
            }
            // Prune: even filling all remaining slots with maxVal cannot reach newRemaining
            if (newRemaining > slotsLeft * maxVal) {
                continue;
            }
            chars[positions.get(idx)] = (char) ('0' + d);
            backtrack(chars, positions, idx + 1, newRemaining, maxVal, result);
        }
    }
}
