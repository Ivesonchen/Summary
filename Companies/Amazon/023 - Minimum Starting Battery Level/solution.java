import java.util.*;

class Solution {
    public long minimumStartingLevel(int[] usage, int maxRecovery) {
        long totalUsage = 0;
        int maxTaskCost = 0;

        for (int cost : usage) {
            totalUsage += cost;
            maxTaskCost = Math.max(maxTaskCost, cost);
        }

        // The generator is most effective on the task with the highest cost.
        long savedEnergy = Math.min(maxTaskCost, maxRecovery);

        // Minimum Battery = Total Energy Needed - Energy Saved + 1 (to keep battery > 0)
        return totalUsage - savedEnergy + 1;
    }
}
