import java.util.*;
import java.math.*;

public class Solution {
    public int[] getClosestDashmart(char[][] city, int[][] locations) {
        int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        int rows = city.length;
        int cols = city[0].length;

        int[][] dist = new int[rows][cols]; // distance from nearest DashMart
        for (int[] d : dist) {
            Arrays.fill(d, -1);
        }

        // Map each location's row,col to its index in locations
        Map<String, Integer> locIndex = new HashMap<>();
        for (int i = 0; i < locations.length; ++i) {
            locIndex.put(locations[i][0] + "," + locations[i][1], i);
        }

        int found = 0; // how many locations have been found
        int[] res = new int[locations.length];
        Arrays.fill(res, -1);

        Queue<int[]> queue = new LinkedList<>();
        for (int r = 0; r < rows; ++r)
            for (int c = 0; c < cols; ++c)
                if (city[r][c] == 'D') {
                    dist[r][c] = 0;
                    queue.offer(new int[]{r, c});
                }

        // BFS with early stop
        while (!queue.isEmpty() && found < locations.length) {
            int[] cur = queue.poll();
            int r = cur[0], c = cur[1];

            // If current cell is a target location, record distance
            String key = r + "," + c;
            if (locIndex.containsKey(key) && res[locIndex.get(key)] == -1) {
                res[locIndex.get(key)] = dist[r][c];
                found++;
            }

            for (int[] dir : dirs) {
                int nr = r + dir[0], nc = c + dir[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && city[nr][nc] == ' ' && dist[nr][nc] == -1) {
                    dist[nr][nc] = dist[r][c] + 1;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        return res;
    }
}
