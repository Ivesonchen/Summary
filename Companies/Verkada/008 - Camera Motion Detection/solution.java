import java.util.*;

class Solution {
    public int[][] getMotionPeriods(int[] times, double[] intensities, double threshold) {
        List<int[]> periods = new ArrayList<>();

        int n = times.length;
        boolean inPeriod = false;
        int periodStart = 0;
        int periodEnd = 0;

        for (int i = 0; i < n; i++) {
            double value = intensities[i];
            int time = times[i];

            if (value >= threshold) {
                if (!inPeriod) {
                    periodStart = time;
                    inPeriod = true;
                }
                periodEnd = time;
            } else {
                if (inPeriod) {
                    periods.add(new int[] {periodStart, periodEnd});
                    inPeriod = false;
                }
            }
        }

        if (inPeriod) {
            periods.add(new int[] {periodStart, periodEnd});
        }

        return periods.toArray(new int[0][]);
    }
}
