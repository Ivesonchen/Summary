import java.util.*;
import java.math.*;

class Solution {
    public int shortestPath(String[][] grid, int fuelCapacity) {
        int m = grid.length, n = grid[0].length;
        int[] start = null;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c].equals("S")) {
                    start = new int[]{r, c};
                    break;
                }
            }
            if (start != null) {
                break;
            }
        }

        // state: (steps, r, c, fuel)
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, start[0], start[1], fuelCapacity});
        
        // To avoid cycles and redundant paths, store max fuel at each cell
        int[][] maxFuelAt = new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(maxFuelAt[i], -1);
        }
        maxFuelAt[start[0]][start[1]] = fuelCapacity;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int steps = current[0], r = current[1], c = current[2], fuel = current[3];

            int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
            for (int[] dir : directions) {
                int dr = dir[0], dc = dir[1];
                int nr = r + dr, nc = c + dc;

                if (0 <= nr && nr < m && 0 <= nc && nc < n && !grid[nr][nc].equals("#")) {
                    if (fuel - 1 < 0) {
                        continue; // Not enough fuel to make the move
                    }

                    if (grid[nr][nc].equals("D")) {
                        return steps + 1;
                    }

                    int newFuel = grid[nr][nc].equals("G") ? fuelCapacity : fuel - 1;
                    
                    // If we reach this cell with more fuel, it's a better path
                    if (newFuel > maxFuelAt[nr][nc]) {
                        maxFuelAt[nr][nc] = newFuel;
                        queue.offer(new int[]{steps + 1, nr, nc, newFuel});
                    }
                }
            }
        }
        
        return -1;
    }
}
