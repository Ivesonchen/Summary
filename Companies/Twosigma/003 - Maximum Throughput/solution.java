import java.util.*;
import java.math.*;

class Solution {
    public int maximumThroughput(List<Integer> throughput, List<Integer> scalingCost, int budget) {
        long left = 0;
        long right = getUpperBound(throughput, scalingCost, budget);
        long answer = 0;

        while (left <= right) {
            long mid = (left + right) / 2;

            if (canReach(mid, throughput, scalingCost, budget)) {
                answer = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return (int) answer;
    }

    private boolean canReach(long target, List<Integer> throughput, List<Integer> scalingCost, int budget) {
        long spent = 0;

        for (int i = 0; i < throughput.size(); i++) {
            long base = throughput.get(i);
            long cost = scalingCost.get(i);

            if (base < target) {
                long times = (target - 1) / base;
                spent += times * cost;

                if (spent > budget) {
                    return false;
                }
            }
        }

        return true;
    }

    private long getUpperBound(List<Integer> throughput, List<Integer> scalingCost, int budget) {
        long limit = Long.MAX_VALUE;

        for (int i = 0; i < throughput.size(); i++) {
            long base = throughput.get(i);
            long cost = scalingCost.get(i);
            long maxValue = base * (1 + budget / cost);
            limit = Math.min(limit, maxValue);
        }

        return limit;
    }
}
