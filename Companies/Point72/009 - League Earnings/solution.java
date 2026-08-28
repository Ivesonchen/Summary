import java.util.*;

class Solution {
    public int[] leagueEarnings(String[] leagues, int[] stadiumCapacities, int[] silverwareCounts, String targetLeague) {
        long scaledTotalEarnings = 0;
        int clubCount = 0;

        for (int i = 0; i < leagues.length; i++) {
            if (!leagues[i].equals(targetLeague)) {
                continue;
            }

            clubCount++;
            scaledTotalEarnings += (long) stadiumCapacities[i] * ticketMultiplier(silverwareCounts[i]);
        }

        long totalMatches = (long) clubCount * (clubCount - 1);
        long totalEarnings = scaledTotalEarnings / 4;
        long averagePerMatch = scaledTotalEarnings / (4 * totalMatches);

        return new int[]{(int) totalEarnings, (int) averagePerMatch};
    }

    private int ticketMultiplier(int silverware) {
        if (silverware > 40) {
            return 6;
        }
        if (silverware > 25) {
            return 5;
        }
        if (silverware > 10) {
            return 4;
        }
        return 2;
    }
}
