import java.util.*;

public class Solution {
    public int[] nearestExit(int[][] matrix, int[] entrance) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] dirs = {-1, 0, 1, 0, -1};

        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[rows][cols];

        queue.offer(new int[] {entrance[0], entrance[1]});
        visited[entrance[0]][entrance[1]] = true;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int row = curr[0];
            int col = curr[1];

            // Check if current cell is an exit (not entrance)
            if ((row != entrance[0] || col != entrance[1]) && isExit(row, col, rows, cols)) {
                return new int[] {row, col};
            }

            // Explore four directions
            for (int i = 0; i < 4; i++) {
                int newRow = row + dirs[i];
                int newCol = col + dirs[i + 1];

                if (isValid(newRow, newCol, rows, cols) && !visited[newRow][newCol] && matrix[newRow][newCol] == 1) {
                    visited[newRow][newCol] = true;
                    queue.offer(new int[] {newRow, newCol});
                }
            }
        }

        return new int[] {-1, -1};
    }

    private boolean isValid(int row, int col, int rows, int cols) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    private boolean isExit(int row, int col, int rows, int cols) {
        return row == 0 || row == rows - 1 || col == 0 || col == cols - 1;
    }
}
