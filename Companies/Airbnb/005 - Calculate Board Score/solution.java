import java.util.*;

class Solution {
    public int calculateScore(String[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        char[][] terrain = new char[rows][cols];
        int[][] crowns = new int[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                terrain[r][c] = board[r][c].charAt(0);
                crowns[r][c] = board[r][c].charAt(1) - '0';
            }
        }

        boolean[][] visited = new boolean[rows][cols];
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int totalScore = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!visited[r][c]) {
                    // BFS to collect one connected area
                    char type = terrain[r][c];
                    Queue<int[]> queue = new LinkedList<>();
                    queue.offer(new int[] {r, c});
                    visited[r][c] = true;
                    int areaSize = 0;
                    int areaCrowns = 0;

                    while (!queue.isEmpty()) {
                        int[] cell = queue.poll();
                        int row = cell[0];
                        int col = cell[1];
                        areaSize = areaSize + 1;
                        areaCrowns = areaCrowns + crowns[row][col];

                        for (int[] dir : dirs) {
                            int nr = row + dir[0];
                            int nc = col + dir[1];
                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && !visited[nr][nc]
                                    && terrain[nr][nc] == type) {
                                visited[nr][nc] = true;
                                queue.offer(new int[] {nr, nc});
                            }
                        }
                    }

                    totalScore = totalScore + areaSize * areaCrowns;
                }
            }
        }

        return totalScore;
    }
}
