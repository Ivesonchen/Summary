import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> islandAreasAndBoundaries(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    // Deduplicate adjacent water cells for this island
                    Set<String> waterSet = new HashSet<>();
                    int area = dfs(grid, visited, i, j, m, n, waterSet);
                    List<Integer> islandInfo = new ArrayList<>();
                    islandInfo.add(area);
                    islandInfo.add(waterSet.size());
                    result.add(islandInfo);
                }
            }
        }

        return result;
    }

    private int dfs(int[][] grid, boolean[][] visited, int row, int col, int m, int n, Set<String> waterSet) {
        if (row < 0 || row >= m || col < 0 || col >= n || visited[row][col] || grid[row][col] == 0) {
            return 0;
        }

        visited[row][col] = true;
        int area = 1;

        int[] dirs = {-1, 0, 1, 0, -1};
        for (int k = 0; k < 4; k++) {
            int newRow = row + dirs[k];
            int newCol = col + dirs[k + 1];

            if (newRow >= 0 && newRow < m && newCol >= 0 && newCol < n) {
                // Count only in-grid water neighbors
                if (grid[newRow][newCol] == 0) {
                    waterSet.add(newRow + "," + newCol);
                } else if (!visited[newRow][newCol]) {
                    area = area + dfs(grid, visited, newRow, newCol, m, n, waterSet);
                }
            }
        }

        return area;
    }
}
