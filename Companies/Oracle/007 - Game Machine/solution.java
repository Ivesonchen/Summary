import java.util.*;
import java.math.*;

class Solution {
    public int bestStart(int[] energyCosts, int[] points, int initialEnergy) {
        int n = points.length;

        long[] costPrefix = new long[n + 1];
        long[] pointPrefix = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            costPrefix[i] = costPrefix[i - 1] + energyCosts[i - 1];
            pointPrefix[i] = pointPrefix[i - 1] + points[i - 1];
        }

        Deque<Integer> candidates = new ArrayDeque<>();

        long bestTotalPoints = Long.MIN_VALUE;
        int bestIndex = -1;

        for (int right = 1; right <= n; right++) {
            int leftCandidate = right - 1;

            // maintain increasing pointPrefix in the deque
            while (!candidates.isEmpty() && pointPrefix[candidates.peekLast()] >= pointPrefix[leftCandidate]) {
                candidates.pollLast();
            }
            candidates.offerLast(leftCandidate);

            long minAllowedCost = costPrefix[right] - initialEnergy;
            while (!candidates.isEmpty() && costPrefix[candidates.peekFirst()] < minAllowedCost) {
                candidates.pollFirst();
            }

            if (!candidates.isEmpty()) {
                int left = candidates.peekFirst();
                long gained = pointPrefix[right] - pointPrefix[left];

                if (gained > bestTotalPoints) {
                    bestTotalPoints = gained;
                    bestIndex = left;
                } else if (gained == bestTotalPoints && left < bestIndex) {
                    bestIndex = left;
                }
            }
        }

        return bestIndex;
    }
}
