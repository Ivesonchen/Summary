import java.util.*;
import java.math.*;
class Solution {

    public int maxMinValue(int[] values, int[] costs, int totalCost) {
        int n = values.length;
        int low = Integer.MAX_VALUE;
        
        for (int i = 0; i < n; i++) {
            if (values[i] < low) {
                low = values[i];
            }
        }

        int high = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int maxTimes = totalCost / costs[i] + 1;
            int maxVal = values[i] * maxTimes;
            if (maxVal < high) {
                high = maxVal;
            }
        }

        // binary search for the largest feasible minimum
        while (low < high) {
            int mid = low + (high - low + 1) / 2;
            if (canReach(values, costs, totalCost, mid)) {
                low = mid;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }

    private boolean canReach(int[] values, int[] costs, int totalCost, int target) {
        int spend = 0;
        for (int i = 0; i < values.length; i++) {
            int timesMinusOne = (target - 1) / values[i];
            if (timesMinusOne > totalCost) return false;
            spend += costs[i] * timesMinusOne;
            if (spend > totalCost) return false;
        }
        return true;
    }

}
