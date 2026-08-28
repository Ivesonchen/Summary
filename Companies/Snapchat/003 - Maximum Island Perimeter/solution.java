import java.util.*;
import java.math.*;

public class Solution {
    public int maxPerimeter(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int maxPerim = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    int perim = dfs(grid, visited, i, j, m, n);
                    if (perim > maxPerim) {
                        maxPerim = perim;
                    }
                }
            }
        }

        return maxPerim;
    }

    private int dfs(int[][] grid, boolean[][] visited, int row, int col, int m, int n) {
        if (row < 0 || row >= m || col < 0 || col >= n || visited[row][col] || grid[row][col] == 0) {
            return 0;
        }

        visited[row][col] = true;
        int perim = 0;

        // Count boundary edges for this cell
        int[] dirs = {-1, 0, 1, 0, 0, -1, 0, 1};
        for (int k = 0; k < 8; k = k + 2) {
            int newRow = row + dirs[k];
            int newCol = col + dirs[k + 1];

            if (newRow < 0 || newRow >= m || newCol < 0 || newCol >= n) {
                // Out of bounds
                perim = perim + 1;
            } else if (grid[newRow][newCol] == 0) {
                perim = perim + 1;
            } else if (!visited[newRow][newCol]) {
                perim = perim + dfs(grid, visited, newRow, newCol, m, n);
            }
        }

        return perim;
    }
}
