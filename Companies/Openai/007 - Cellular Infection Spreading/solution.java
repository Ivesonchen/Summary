import java.util.*;
import java.math.*;

class Solution {
    public int daysToStabilize(int[][] grid, int threshold) {
        int rows = grid.length;
        int cols = grid[0].length;

        int[][] neighborCount = new int[rows][cols];
        boolean[][] scheduled = new boolean[rows][cols];
        Queue<int[]> queue = new ArrayDeque<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    queue.add(new int[] {r, c});
                }
            }
        }

        if (queue.isEmpty()) {
            return 0;
        }

        int[][] dirs = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
        int days = 0;

        while (!queue.isEmpty()) {
            List<int[]> nextFrontier = new ArrayList<>();
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                int[] cell = queue.poll();
                int row = cell[0];
                int col = cell[1];

                for (int[] dir : dirs) {
                    int nr = row + dir[0];
                    int nc = col + dir[1];

                    if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                        continue;
                    }
                    if (grid[nr][nc] != 0 || scheduled[nr][nc]) {
                        continue;
                    }

                    neighborCount[nr][nc]++;

                    if (neighborCount[nr][nc] >= threshold) {
                        scheduled[nr][nc] = true;
                        nextFrontier.add(new int[] {nr, nc});
                    }
                }
            }

            if (nextFrontier.isEmpty()) {
                break;
            }

            for (int[] cell : nextFrontier) {
                grid[cell[0]][cell[1]] = 1;
                queue.add(cell);
            }

            days++;
        }

        return days;
    }
}
