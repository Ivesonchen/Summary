import java.util.*;

class Solution {
    public int maxOverlap(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];

        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }

        Arrays.sort(starts);
        Arrays.sort(ends);

        int count = 0;
        int maxCount = 0;
        int i = 0, j = 0;

        while (i < n || j < n) {
            if (i < n && (j == n || starts[i] <= ends[j])) {
                // Process start
                count++;
                maxCount = Math.max(maxCount, count);
                i++;
            } else {
                // Process end
                count--;
                j++;
            }
        }

        return maxCount;
    }
}
