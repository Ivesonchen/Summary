import java.util.*;
import java.math.*;

class Solution {
    public int escapeTime(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] start = new int[2], pStart = new int[2];
        int[][] fireTime = new int[m][n];
        // Initialize fire times and locate U and P
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                fireTime[i][j] = Integer.MAX_VALUE;
                if (grid[i][j] == 'U') {
                    start[0] = i;
                    start[1] = j;
                } else if (grid[i][j] == 'P') {
                    pStart[0] = i;
                    pStart[1] = j;
                }
            }
        }
        // BFS for threat spread
        Queue<int[]> fireQ = new LinkedList<>();
        fireQ.offer(pStart);
        fireTime[pStart[0]][pStart[1]] = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!fireQ.isEmpty()) {
            int[] f = fireQ.poll();
            for (int[] d : dirs) {
                int ni = f[0] + d[0], nj = f[1] + d[1];
                if (ni >= 0 && ni < m && nj >= 0 && nj < n && grid[ni][nj] != 'X'
                        && fireTime[ni][nj] == Integer.MAX_VALUE) {
                    fireTime[ni][nj] = fireTime[f[0]][f[1]] + 1;
                    fireQ.offer(new int[] {ni, nj});
                }
            }
        }
        // BFS for U's escape
        boolean[][] seen = new boolean[m][n];
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[] {start[0], start[1], 0});
        seen[start[0]][start[1]] = true;
        while (!q.isEmpty()) {
            int[] u = q.poll();
            int i = u[0], j = u[1], t = u[2];
            // If at boundary → escaped
            if (i == 0 || i == m - 1 || j == 0 || j == n - 1) {
                return t;
            }
            for (int[] d : dirs) {
                int ni = i + d[0], nj = j + d[1], nt = t + 1;
                if (ni >= 0 && ni < m && nj >= 0 && nj < n && !seen[ni][nj] && grid[ni][nj] != 'X'
                        && nt < fireTime[ni][nj]) {
                    seen[ni][nj] = true;
                    q.offer(new int[] {ni, nj, nt});
                }
            }
        }
        return -1;
    }
}
