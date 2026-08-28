import java.util.*;
import java.math.*;

class Solution {
    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int countCoveredClusters(int[][] availability, int[][] users) {
        int m = users.length, n = users[0].length;
        boolean[][] visited = new boolean[m][n];
        int coveredClusters = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (users[i][j] == 1 && !visited[i][j]) {
                    // Start BFS for a new cluster
                    boolean covered = true;
                    Queue<int[]> queue = new LinkedList<>();
                    queue.offer(new int[] {i, j});
                    visited[i][j] = true;

                    while (!queue.isEmpty()) {
                        int[] cell = queue.poll();
                        int x = cell[0], y = cell[1];

                        if (availability[x][y] != 1)
                            covered = false;

                        for (int[] d : DIRS) {
                            int nx = x + d[0], ny = y + d[1];
                            if (nx >= 0 && nx < m && ny >= 0 && ny < n && users[nx][ny] == 1 && !visited[nx][ny]) {
                                queue.offer(new int[] {nx, ny});
                                visited[nx][ny] = true;
                            }
                        }
                    }

                    if (covered)
                        coveredClusters++;
                }
            }
        }
        return coveredClusters;
    }
}
