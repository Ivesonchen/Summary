import java.util.*;
import java.math.*;

public class TicTacToe {
    private int n, m, k;
    private int[][] board;

    public TicTacToe(int n, int m, int k) {
        this.n = n;
        this.m = m;
        this.k = k;
        this.board = new int[n][m];
    }

    public int move(int row, int col, int player) {
        board[row][col] = player;

        // Check if this move results in a win
        if (checkWin(row, col, player)) {
            return player;
        }

        return 0; // No winner yet
    }

    private boolean checkWin(int row, int col, int player) {
        // Check all four directions: horizontal, vertical, diagonal, anti-diagonal
        int[][] directions = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};

        for (int[] dir : directions) {
            int count = 1; // Count the current piece

            // Check in positive direction
            int r = row + dir[0], c = col + dir[1];
            while (r >= 0 && r < n && c >= 0 && c < m && board[r][c] == player) {
                count++;
                r += dir[0];
                c += dir[1];
            }

            // Check in negative direction
            r = row - dir[0];
            c = col - dir[1];
            while (r >= 0 && r < n && c >= 0 && c < m && board[r][c] == player) {
                count++;
                r -= dir[0];
                c -= dir[1];
            }

            if (count >= k) {
                return true;
            }
        }

        return false;
    }
}
