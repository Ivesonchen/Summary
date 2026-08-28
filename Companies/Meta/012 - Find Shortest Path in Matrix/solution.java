import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> findShortestPath(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        List<Integer> res = new ArrayList<>();

        if (grid[0][0] == 0 || grid[m - 1][n - 1] == 0)
            return res;

        int[][] dirs = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

        Map<String, String> parentMap = new HashMap<>(); // Key: current cell; Value: parent cell
        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{0, 0});
        parentMap.put(getKey(0, 0), null);

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] cur = q.poll();

                if (cur[0] == m - 1 && cur[1] == n - 1) {
                    break;
                }

                for (int[] dir : dirs) {
                    int x = cur[0] + dir[0], y = cur[1] + dir[1];
                    if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] != 0 && !parentMap.containsKey(getKey(x, y))) {
                        q.offer(new int[]{x, y});
                        parentMap.put(getKey(x, y), getKey(cur[0], cur[1]));
                    }
                }
            }
        }

        // Construct the shortest path backwards
        String key = getKey(m - 1, n - 1);
        while (parentMap.containsKey(key)) {
            String[] coordinate = key.split(",");
            int x = Integer.parseInt(coordinate[0]), y = Integer.parseInt(coordinate[1]);
            res.add(0, grid[x][y]);
            key = parentMap.get(key);
        }

        return res;
    }

    private String getKey(int x, int y) {
        return x + "," + y;
    }
}
