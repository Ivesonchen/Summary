import java.util.Arrays;

class Solution {
    public int[] findNearestCheckpoints(int[][] coordinates, int[] distances, double threshold) {
        int n = coordinates.length;
        int m = distances.length;

        double[] pathLen = new double[n];
        for (int i = 1; i < n; i++) {
            double dx = coordinates[i][0] - coordinates[i - 1][0];
            double dy = coordinates[i][1] - coordinates[i - 1][1];
            pathLen[i] = pathLen[i - 1] + Math.sqrt(dx * dx + dy * dy);
        }

        double thresholdSq = threshold * threshold;
        int[] result = new int[m];
        int segIdx = 0;

        for (int qi = 0; qi < m; qi++) {
            double dist = distances[qi];

            while (segIdx < n - 2 && pathLen[segIdx + 1] <= dist) {
                segIdx++;
            }

            double segLen = pathLen[segIdx + 1] - pathLen[segIdx];
            double t = (dist - pathLen[segIdx]) / segLen;
            double cx = coordinates[segIdx][0] + t * (coordinates[segIdx + 1][0] - coordinates[segIdx][0]);
            double cy = coordinates[segIdx][1] + t * (coordinates[segIdx + 1][1] - coordinates[segIdx][1]);

            // Find nearest waypoint within threshold; ties resolved by smaller index
            int nearestIdx = -1;
            double nearestDistSq = Double.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                double dx = coordinates[i][0] - cx;
                double dy = coordinates[i][1] - cy;
                double dSq = dx * dx + dy * dy;
                if (dSq <= thresholdSq && dSq < nearestDistSq) {
                    nearestDistSq = dSq;
                    nearestIdx = i;
                }
            }

            result[qi] = nearestIdx;
        }

        return result;
    }
}
