import java.util.*;
import java.math.*;

class Solution {
    public int sumIslandsMax(List<List<Integer>> grid) {
        if (grid == null || grid.size() == 0) return 0;
        
        int s = 0;
        for (int i = 0; i < grid.size(); i++) {
            for (int j = 0; j < grid.get(0).size(); j++) {
                if (grid.get(i).get(j) > 0) {
                    int[] m = new int[] {0};
                    dfs(i, j, grid, m);
                    s += m[0];
                }
            }
        }
        return s;
    }

    private void dfs(int i, int j, List<List<Integer>> grid, int[] m) {
        // m is to record the max number of this island
        m[0] = Math.max(m[0], grid.get(i).get(j));
        grid.get(i).set(j, 0);
        int[][] directions = { {0, 1}, {1, 0}, {0, -1}, {-1, 0} };
        for (int[] dir : directions) {
            int ni = i + dir[0];
            int nj = j + dir[1];
            if (ni >= 0 && ni < grid.size() && nj >= 0 && nj < grid.get(0).size() && grid.get(ni).get(nj) > 0) {
                dfs(ni, nj, grid, m);
            }
        }
    }
}
