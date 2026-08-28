import java.util.*;

class Solution {
    public int[] garageOccupancyCounts(int n, int[][] tickets) {
        int[] diff = new int[n + 1];

        if (tickets != null) {
            for (int i = 0; i < tickets.length; i++) {
                int entry = tickets[i][0];
                int exit = tickets[i][1];

                diff[entry] = diff[entry] + 1;

                int next = exit + 1;
                if (next < diff.length) {
                    diff[next] = diff[next] - 1;
                }
            }
        }

        int[] counts = new int[n];
        int cur = 0;
        for (int t = 0; t < n; t++) {
            cur = cur + diff[t];
            counts[t] = cur;
        }

        return counts;
    }
}
