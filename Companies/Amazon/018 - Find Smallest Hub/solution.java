import java.util.*;
import java.math.*;

class Solution {
    public int findSmallestHub(List<Integer> capacities, List<List<String>> intervals, int requiredCapacity, String taskInterval) {
        int bestIndex = -1;
        int bestCapacity = Integer.MAX_VALUE;
        String[] taskParts = taskInterval.split(":");
        int ts = Integer.parseInt(taskParts[0]);
        int te = Integer.parseInt(taskParts[1]);
        int n = capacities.size();

        for (int i = 0; i < n; i++) {
            int cap = capacities.get(i);
            if (cap < requiredCapacity) {
                continue;
            }

            boolean conflict = false;
            for (String str : intervals.get(i)) {
                String[] parts = str.split(":");
                int s = Integer.parseInt(parts[0]);
                int e = Integer.parseInt(parts[1]);
                // Overlap occurs unless (e <= ts) or (te <= s)
                if (!(e <= ts || te <= s)) {
                    conflict = true;
                    break;
                }
            }
            if (conflict) {
                continue;
            }

            if (cap < bestCapacity) {
                bestCapacity = cap;
                bestIndex = i;
            }
        }

        return bestIndex;
    }
}
