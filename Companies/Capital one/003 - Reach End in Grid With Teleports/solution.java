import java.util.*;
import java.math.*;

class Solution {
    public int reachEnd(int n, int m, int[][] grid, int[][] teleports) {
        Map<Long, long[]> teleportMap = new HashMap<>();
        for (int[] tp : teleports) {
            long key = (long) tp[0] * m + tp[1];
            teleportMap.put(key, new long[]{tp[2], tp[3]});
        }

        Set<Long> visited = new HashSet<>();
        int row = 0;
        int col = 0;
        int steps = 0;

        while (true) {
            long pos = (long) row * m + col;

            if (visited.contains(pos)) {
                return -2;
            }
            visited.add(pos);
            steps = steps + 1;

            // Check if reached destination
            if (row == n - 1 && col == m - 1) {
                return steps;
            }

            // Check if current cell is a teleport entrance
            if (teleportMap.containsKey(pos)) {
                long[] exit = teleportMap.get(pos);
                int exitRow = (int) exit[0];
                int exitCol = (int) exit[1];

                long exitPos = (long) exitRow * m + exitCol;
                if (visited.contains(exitPos)) {
                    return -2;
                }
                visited.add(exitPos);
                steps = steps + 1;

                // Check if teleport exit is the destination
                if (exitRow == n - 1 && exitCol == m - 1) {
                    return steps;
                }

                row = exitRow;
                col = exitCol;
            }

            // Move right
            int nextCol = col + 1;
            if (nextCol >= m || grid[row][nextCol] == 1) {
                return -1;
            }

            col = nextCol;
        }
    }
}
