import java.util.*;
import java.math.*;

class Solution {
    public int[] maxVacationDays(int[][] days) {
        int n = days.length;
        int m = days[0].length;

        // dp[city] = [totalDays, -totalFlights] — maximize via custom comparison
        int[][] dp = new int[m][2];
        for (int j = 0; j < m; j++) {
            dp[j][0] = days[0][j];
            dp[j][1] = (j == 0) ? 0 : -1;
        }

        for (int week = 1; week < n; week++) {
            int[][] newDp = new int[m][2];
            for (int dst = 0; dst < m; dst++) {
                newDp[dst][0] = -1;
                newDp[dst][1] = 0;
            }
            
            for (int dst = 0; dst < m; dst++) {
                for (int src = 0; src < m; src++) {
                    int flightCost = (src == dst) ? 0 : -1;
                    int[] candidate = {dp[src][0] + days[week][dst], dp[src][1] + flightCost};
                    
                    // Compare tuples: first by totalDays, then by -totalFlights
                    if (candidate[0] > newDp[dst][0] || 
                        (candidate[0] == newDp[dst][0] && candidate[1] > newDp[dst][1])) {
                        newDp[dst][0] = candidate[0];
                        newDp[dst][1] = candidate[1];
                    }
                }
            }
            dp = newDp;
        }

        // Find the best result
        int[] best = dp[0];
        for (int i = 1; i < m; i++) {
            if (dp[i][0] > best[0] || (dp[i][0] == best[0] && dp[i][1] > best[1])) {
                best = dp[i];
            }
        }

        return new int[]{best[0], -best[1]};
    }
}
