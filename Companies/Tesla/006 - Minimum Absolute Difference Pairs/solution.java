import java.util.*;

class Solution {
    public List<List<Integer>> findMinDiffPairs(int[] latencies) {
        Arrays.sort(latencies);

        int minDiff = Integer.MAX_VALUE;
        for (int i = 1; i < latencies.length; i++) {
            minDiff = Math.min(minDiff, latencies[i] - latencies[i - 1]);
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int i = 1; i < latencies.length; i++) {
            if (latencies[i] - latencies[i - 1] == minDiff) {
                result.add(Arrays.asList(latencies[i - 1], latencies[i]));
            }
        }
        return result;
    }
}
