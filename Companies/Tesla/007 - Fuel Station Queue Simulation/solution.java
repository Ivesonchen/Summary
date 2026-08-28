import java.util.*;

class Solution {
    public int solution(int[] A, int X, int Y, int Z) {
        if (A == null || A.length == 0) {
            return 0;
        }

        long[] finishTime = {0, 0, 0};
        long[] fuel = {X, Y, Z};
        long frontTime = 0;
        long maxStartTime = 0;

        for (int i = 0; i < A.length; i++) {
            long demand = A[i];
            long t = frontTime;

            while (true) {
                int chosen = -1;

                for (int d = 0; d < 3; d++) {
                    if (finishTime[d] <= t && fuel[d] >= demand) {
                        chosen = d;
                        break;
                    }
                }

                if (chosen != -1) {
                    maxStartTime = Math.max(maxStartTime, t);
                    fuel[chosen] = fuel[chosen] - demand;
                    finishTime[chosen] = t + demand;
                    frontTime = t;
                    break;
                }

                // Advance to the next dispenser completion event.
                long nextFinish = Long.MAX_VALUE;
                for (int d = 0; d < 3; d++) {
                    if (finishTime[d] > t) {
                        nextFinish = Math.min(nextFinish, finishTime[d]);
                    }
                }

                if (nextFinish == Long.MAX_VALUE) {
                    return -1;
                }

                t = nextFinish;
            }
        }

        return (int) maxStartTime;
    }
}
