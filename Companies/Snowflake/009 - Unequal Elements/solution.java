import java.util.*;
import java.math.*;

class Solution {
    public int findMaxLength(List<Double> elements, int k) {
        if (elements == null || elements.isEmpty()) {
            return 0;
        }

        // For each transition count, maintain the best length ending with each element
        List<Map<Double, Integer>> dp = new ArrayList<>();
        for (int i = 0; i <= k; i++) {
            dp.add(new HashMap<>());
        }

        dp.get(0).put(elements.get(0), 1);

        // Track best lengths for quick access
        int[] bestLengths = new int[k + 1];
        Arrays.fill(bestLengths, 1);

        for (int i = 1; i < elements.size(); i++) {
            double currElement = elements.get(i);

            for (int t = k; t >= 0; t--) {
                // Extend existing sequence with same element
                int sameLength = dp.get(t).getOrDefault(currElement, 0) + 1;

                // Create transition from previous level
                int transitionLength;
                if (t == 0) {
                    transitionLength = 1;
                } else {
                    // Find best length from t-1 that doesn't end with currElement
                    int maxPrev = 0;
                    for (Map.Entry<Double, Integer> e : dp.get(t - 1).entrySet()) {
                        if (e.getKey() != currElement) {
                            maxPrev = Math.max(maxPrev, e.getValue());
                        }
                    }
                    transitionLength = maxPrev + 1;
                }

                int newLength = Math.max(sameLength, transitionLength);

                if (newLength > dp.get(t).getOrDefault(currElement, 0)) {
                    dp.get(t).put(currElement, newLength);
                    bestLengths[t] = Math.max(bestLengths[t], newLength);
                }
            }
        }

        // Return the best across all transition counts
        int result = 0;
        for (int len : bestLengths) {
            result = Math.max(result, len);
        }
        return result;
    }
}
