import java.util.*;

public class Solution {
    public boolean canColorGrid(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] group = new int[rows][cols]; // -2 is unvisited, 0/1 is bipartite groups
        for (int r = 0; r < rows; r++) {
            Arrays.fill(group[r], -2);
        }

        int[][] dir = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for (int sr = 0; sr < rows; sr++) {
            for (int sc = 0; sc < cols; sc++) {
                if (grid[sr][sc] == -1) {
                    continue;
                }
                if (group[sr][sc] != -2) {
                    continue;
                }

                ArrayDeque<int[]> q = new ArrayDeque<>();
                ArrayList<int[]> component = new ArrayList<>();

                q.add(new int[] {sr, sc});
                group[sr][sc] = 0;
                component.add(new int[] {sr, sc});

                // BFS to assign groups, validate bipartite within component
                while (!q.isEmpty()) {
                    int[] cur = q.poll();
                    int r = cur[0];
                    int c = cur[1];

                    for (int[] d : dir) {
                        int nr = r + d[0];
                        int nc = c + d[1];
                        if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                            continue;
                        }
                        if (grid[nr][nc] == -1) {
                            continue;
                        }

                        if (group[nr][nc] == -2) {
                            group[nr][nc] = 1 - group[r][c];
                            q.add(new int[] {nr, nc});
                            component.add(new int[] {nr, nc});
                        } else if (group[nr][nc] == group[r][c]) {
                            return false;
                        }
                    }
                }

                // Check each component can be flipped as a whole
                boolean canA = true;
                boolean canB = true;

                for (int[] cell : component) {
                    int r = cell[0];
                    int c = cell[1];
                    if (grid[r][c] == 0 || grid[r][c] == 1) {
                        int g = group[r][c];
                        int fixed = grid[r][c];

                        if (g != fixed) {
                            canA = false;
                        }
                        if ((1 - g) != fixed) {
                            canB = false;
                        }
                        if (!canA && !canB) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
