import java.util.Arrays;
import java.util.List;

class Solution {
    public int minBuildCost(List<List<Integer>> costs) {
        int total = 0;
        for (List<Integer> options : costs) {
            int min = Integer.MAX_VALUE;
            for (int cost : options) {
                min = Math.min(min, cost);
            }
            total += min;
        }

        return total;
    }
}
