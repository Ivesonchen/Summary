import java.util.*;
import java.math.*;

class Solution {
    public int findMinCostHikingDay(int[] base, int[][] snow) {
        int n = base.length;
        int days = snow.length;

        int[] accSnow = new int[n];
        int[] noSnowDays = new int[n];

        int bestDay = -1;
        int bestCost = Integer.MAX_VALUE;

        for (int d = 0; d < days; d++) {
            // Update snow accumulation and melting
            for (int i = 0; i < n; i++) {
                if (snow[d][i] > 0) {
                    accSnow[i] += snow[d][i];
                    noSnowDays[i] = 0;
                } else {
                    noSnowDays[i]++;
                    // Melting starts on the 3rd consecutive no-snow day
                    if (noSnowDays[i] >= 3 && accSnow[i] > 0) {
                        accSnow[i]--;
                    }
                }
            }

            // Check hiking feasibility and calculate climb cost
            boolean canHike = true;
            int climbCost = 0;

            for (int i = 0; i < n - 1; i++) {
                int currElev = base[i] + accSnow[i];
                int nextElev = base[i + 1] + accSnow[i + 1];

                // Can only climb at most 1 unit
                if (nextElev > currElev + 1) {
                    canHike = false;
                    break;
                }

                if (nextElev > currElev) {
                    climbCost += nextElev - currElev;
                }
            }

            // Update best day if this day has lower cost
            if (canHike && climbCost < bestCost) {
                bestDay = d;
                bestCost = climbCost;
            }
        }

        return bestDay;
    }
}
