import java.util.*;
import java.math.*;

class Solution {
    public String[] simulateMove(String[] board, int row, int col, String player) {
        int size = board.length;
        if (size == 0) {
            return new String[0];
        }
        if (!player.equals("B") && !player.equals("W")) {
            return board.clone();
        }
        if (row < 0 || row >= size || col < 0 || col >= size) {
            return board.clone();
        }
        if (board[row].charAt(col) != '.') {
            return board.clone();
        }

        String foe = player.equals("B") ? "W" : "B";
        char[][] grid = new char[size][];
        for (int i = 0; i < size; i++) {
            grid[i] = board[i].toCharArray();
        }
        
        int[][] dirs = {
            {-1, -1},
            {-1, 0},
            {-1, 1},
            {0, -1},
            {0, 1},
            {1, -1},
            {1, 0},
            {1, 1}
        };
        List<int[]> flips = new ArrayList<>();

        for (int[] dir : dirs) {
            int dr = dir[0];
            int dc = dir[1];
            int nr = row + dr;
            int nc = col + dc;
            List<int[]> path = new ArrayList<>();

            // Only bounded runs of opponent pieces can be captured.
            while (nr >= 0 && nr < size && nc >= 0 && nc < size && grid[nr][nc] == foe.charAt(0)) {
                path.add(new int[]{nr, nc});
                nr += dr;
                nc += dc;
            }

            if (!path.isEmpty() && nr >= 0 && nr < size && nc >= 0 && nc < size && grid[nr][nc] == player.charAt(0)) {
                flips.addAll(path);
            }
        }

        if (flips.isEmpty()) {
            return board.clone();
        }

        grid[row][col] = player.charAt(0);
        for (int[] flip : flips) {
            int nr = flip[0];
            int nc = flip[1];
            grid[nr][nc] = player.charAt(0);
        }

        String[] result = new String[size];
        for (int i = 0; i < size; i++) {
            result[i] = new String(grid[i]);
        }
        return result;
    }
}
