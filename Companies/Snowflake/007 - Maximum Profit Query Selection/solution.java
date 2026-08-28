import java.util.*;

class Solution {
    public int[] maxProfitQuery(int[][] queries, int k) {
        if (queries == null || queries.length == 0) {
            return new int[]{0, -1};
        }

        int bestProfit = 0;
        int bestIndex = -1;

        for (int i = 0; i < queries.length; i++) {
            int time = queries[i][0];
            int profitPerRun = queries[i][1];

            int runs = k / time;
            int totalProfit = runs * profitPerRun;

            if (totalProfit > bestProfit) {
                bestProfit = totalProfit;
                bestIndex = i;
            }
        }

        if (bestProfit == 0) {
            return new int[]{0, -1};
        }

        return new int[]{bestProfit, bestIndex};
    }
}
