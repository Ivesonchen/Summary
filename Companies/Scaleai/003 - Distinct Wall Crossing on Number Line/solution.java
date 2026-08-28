import java.util.*;

class Solution {
    public int maxDistinctWalls(double[] wallCoordinates, int[] wallCosts, int E) {
        List<double[]> leftWalls = new ArrayList<>();
        List<double[]> rightWalls = new ArrayList<>();

        int count = wallCoordinates.length;
        int idx = 0;

        // Separate walls into left (negative) and right (positive) lists
        while (idx < count) {
            double pos = wallCoordinates[idx];
            double cost = (double) wallCosts[idx];

            if (pos < 0) {
                leftWalls.add(new double[] {Math.abs(pos), cost});
            } else {
                rightWalls.add(new double[] {pos, cost});
            }
            idx = idx + 1;
        }

        Collections.sort(leftWalls, (a, b) -> Double.compare(a[0], b[0]));
        Collections.sort(rightWalls, (a, b) -> Double.compare(a[0], b[0]));

        long[] leftPrefix = getPrefixCosts(leftWalls);
        long[] rightPrefix = getPrefixCosts(rightWalls);

        int maxWalls = 0;

        // One-way Left
        int leftOnly = countMax(leftPrefix, E);
        if (leftOnly > maxWalls) {
            maxWalls = leftOnly;
        }

        // One-way Right
        int rightOnly = countMax(rightPrefix, E);
        if (rightOnly > maxWalls) {
            maxWalls = rightOnly;
        }

        // Left then Right (Round trip on Left)
        int leftRight = countRoundTrip(leftPrefix, rightPrefix, E);
        if (leftRight > maxWalls) {
            maxWalls = leftRight;
        }

        // Right then Left (Round trip on Right)
        int rightLeft = countRoundTrip(rightPrefix, leftPrefix, E);
        if (rightLeft > maxWalls) {
            maxWalls = rightLeft;
        }

        return maxWalls;
    }

    private long[] getPrefixCosts(List<double[]> walls) {
        int size = walls.size();
        long[] prefix = new long[size];
        long costSum = 0;
        int i = 0;

        while (i < size) {
            double[] wall = walls.get(i);
            double pos = wall[0];
            int cost = (int) wall[1];

            costSum = costSum + cost;

            long totalIntervals = (long) Math.floor(pos) + 1;
            long wallsCrossed = i + 1;
            long emptySteps = totalIntervals - wallsCrossed;

            prefix[i] = costSum + emptySteps;
            i = i + 1;
        }
        return prefix;
    }

    private int countMax(long[] costs, long energy) {
        int low = 0;
        int high = costs.length - 1;
        int res = 0;

        // Find maximum reachable wall index
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (costs[mid] <= energy) {
                res = mid + 1;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return res;
    }

    private int countRoundTrip(long[] primary, long[] secondary, long energy) {
        int maxCount = 0;
        int pLen = primary.length;
        int sLen = secondary.length;

        int i = 0;
        int j = sLen - 1; // j starts at the largest possible number of walls on the secondary side

        while (i < pLen) {
            long tripCost = primary[i] * 2;

            if (tripCost > energy) {
                break; 
            }

            long remaining = energy - tripCost;

            while (j >= 0) {
                if (secondary[j] <= remaining) {
                    break;
                }
                j = j - 1;
            }

            if (j >= 0) {
                int total = (i + 1) + (j + 1);
                if (total > maxCount) {
                    maxCount = total;
                }
            }
            i = i + 1;
        }
        return maxCount;
    }
}
