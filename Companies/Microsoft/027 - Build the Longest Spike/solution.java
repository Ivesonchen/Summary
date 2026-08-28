import java.util.*;
import java.math.*;

class Solution {
    public int longestSpike(int[] arr) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int num : arr) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        // Sort distinct values
        List<Integer> distinctValues = new ArrayList<>(frequency.keySet());
        Collections.sort(distinctValues);

        // Calculate how many values appear at least twice
        int countAtLeastTwo = 0;
        for (int val : distinctValues) {
            if (frequency.get(val) >= 2) {
                countAtLeastTwo++;
            }
        }

        int distinctCount = distinctValues.size();
        int largest = distinctValues.get(distinctCount - 1);
        boolean largestHasAtLeastTwo = (frequency.get(largest) >= 2);

        // If the largest distinct value can appear twice, we skip it once in the decreasing part
        if (largestHasAtLeastTwo) {
            return distinctCount + (countAtLeastTwo - 1);
        } else {
            return distinctCount + countAtLeastTwo;
        }
     }
}
