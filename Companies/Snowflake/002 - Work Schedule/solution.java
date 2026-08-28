import java.util.*;
import java.math.*;

class Solution {
    public List<String> findSchedules(int workHours, int dayHours, String pattern) {
        List<String> result = new ArrayList<>();

        // Identify fixed hours and collect '?' positions
        int fixedSum = 0;
        List<Integer> unknownIndices = new ArrayList<>();
        for (int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            if (ch == '?') {
                unknownIndices.add(i);
            } else {
                fixedSum += Character.getNumericValue(ch);
            }
        }

        int targetRemaining = workHours - fixedSum;
        backtrackSchedule(0, 0, new ArrayList<>(), unknownIndices, targetRemaining, dayHours, pattern, result);
        Collections.sort(result);
        return result;
    }

    private void backtrackSchedule(
        int idx,
        int currentSum,
        List<Integer> path,
        List<Integer> unknownIndices,
        int targetRemaining,
        int dayHours,
        String pattern,
        List<String> result
    ) {
        if (idx == unknownIndices.size()) {
            if (currentSum == targetRemaining) {
                char[] temp = pattern.toCharArray();
                for (int j = 0; j < unknownIndices.size(); j++) {
                    temp[unknownIndices.get(j)] = Character.forDigit(path.get(j), 10);
                }
                result.add(new String(temp));
            }
            return;
        }

        int maxVal = Math.min(dayHours, targetRemaining - currentSum);
        for (int val = 0; val <= maxVal; val++) {
            path.add(val);
            backtrackSchedule(idx + 1, currentSum + val, path, unknownIndices, targetRemaining, dayHours, pattern, result);
            path.remove(path.size() - 1);
        }
    }
}
