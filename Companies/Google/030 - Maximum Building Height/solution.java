import java.util.*;

public class Solution {
    public int bfs(char[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        
        // Enqueue all 'P' positions
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 'P') {
                    q.offer(new int[] { i, j });
                }
            }
        }

        int[][] dirs = {{ 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 }};
        int height = 1;
        int res = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                int[] cur = q.poll();

                for (int[] d : dirs) {
                    int ni = cur[0] + d[0];
                    int nj = cur[1] + d[1];

                    if (ni >= 0 && ni < grid.length && nj >= 0 && nj < grid[0].length && grid[ni][nj] == '-') {
                        grid[ni][nj] = (char) (height + '0'); // mark as visited
                        q.offer(new int[] { ni, nj });
                        res = Math.max(res, height);
                    }
                }
            }
            height++;
        }
        
        return res;
    }
}
