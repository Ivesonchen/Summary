import java.util.*;
import java.math.*;

class State {
    int x, y;
    char method;
    int time, cost;

    State(int x, int y, char method, int time, int cost) {
        this.x = x;
        this.y = y;
        this.method = method;
        this.time = time;
        this.cost = cost;
    }
}

public class Solution {
    private static final int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public String findOptimalCommute(char[][] grid, String[] modes, int[] costs, int[] times) {
        if (grid == null || grid.length == 0)
            return "";

        int[] source = null, destination = null;
        int height = grid.length;
        int width = grid[0].length;

        // Find source and destination positions
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (grid[i][j] == 'S') {
                    source = new int[] {i, j};
                } else if (grid[i][j] == 'D') {
                    destination = new int[] {i, j};
                }
            }
        }

        if (source == null || destination == null)
            return null;

        if (source[0] == destination[0] && source[1] == destination[1])
            return modes[0];

        // Prioritize by time first, then by cost
        PriorityQueue<State> pq = new PriorityQueue<>((a, b) -> {
            if (a.time != b.time) {
                return Integer.compare(a.time, b.time);
            }
            return Integer.compare(a.cost, b.cost);
        });

        boolean[][] visited = new boolean[height][width];
        visited[source[0]][source[1]] = true;

        // Initialize with neighbors of source
        for (int[] dir : dirs) {
            int nextX = source[0] + dir[0];
            int nextY = source[1] + dir[1];

            if (isValidMove(nextX, nextY, height, width, visited, grid)) {
                char transportMode = grid[nextX][nextY];
                if (transportMode != 'X') {
                    pq.offer(new State(nextX, nextY, transportMode, 0, 0));
                }
            }
        }

        // Dijkstra's algorithm
        while (!pq.isEmpty()) {
            State current = pq.poll();

            if (visited[current.x][current.y]) {
                continue;
            }

            visited[current.x][current.y] = true;

            // Check if reached destination
            if (current.x == destination[0] && current.y == destination[1]) {
                return modes[current.method - '1'];
            }

            // Explore neighbors with same transportation mode
            for (int[] dir : dirs) {
                int nextX = current.x + dir[0];
                int nextY = current.y + dir[1];

                if (isValidMove(nextX, nextY, height, width, visited, grid)) {
                    char nextCell = grid[nextX][nextY];
                    // Can move to destination or same transportation mode
                    if (nextCell == 'D' || nextCell == current.method) {
                        int modeIndex = current.method - '1';
                        pq.offer(new State(nextX, nextY, current.method, current.time + times[modeIndex],
                                current.cost + costs[modeIndex]));
                    }
                }
            }
        }

        return "";
    }

    private boolean isValidMove(int x, int y, int height, int width, boolean[][] visited, char[][] grid) {
        return x >= 0 && x < height && y >= 0 && y < width && !visited[x][y] && grid[x][y] != 'X';
    }
}
