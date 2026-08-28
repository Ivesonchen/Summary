import java.util.*;
import java.math.*;

class Solution {
    public int minimumNumberOfMoves(String[] grid) {
        int N = grid.length;
        int M = grid[0].length();

        // Convert input strings to a character matrix
        char[][] matrix = new char[N][M];
        for (int i = 0; i < N; i++) {
            matrix[i] = grid[i].toCharArray();
        }

        int moves = 0;

        // 1) Handle most of the grid where we have 4 positions forming a group
        for (int r = 0; r < N / 2; r++) {
            for (int c = 0; c < M / 2; c++) {
                char a = matrix[r][c];
                char b = matrix[r][M - 1 - c];
                char d = matrix[N - 1 - r][c];
                char e = matrix[N - 1 - r][M - 1 - c];

                // Count how many of these four are 'B'
                int blackCount = 0;
                if (a == 'B') blackCount++;
                if (b == 'B') blackCount++;
                if (d == 'B') blackCount++;
                if (e == 'B') blackCount++;

                // costB: flips needed if we unify the group to 'B'
                // costW: flips needed if we unify the group to 'W'
                int costB = 4 - blackCount;
                int costW = blackCount;
                moves += Math.min(costB, costW);
            }
        }

        // 2) If N is odd, handle the middle row (only needs row symmetry)
        if (N % 2 == 1) {
            int r = N / 2; // The middle row
            for (int c = 0; c < M / 2; c++) {
                if (matrix[r][c] != matrix[r][M - 1 - c]) {
                    moves++;
                }
            }
        }

        // 3) If M is odd, handle the middle column (only needs column symmetry)
        if (M % 2 == 1) {
            int c = M / 2; // The middle column
            for (int r = 0; r < N / 2; r++) {
                if (matrix[r][c] != matrix[N - 1 - r][c]) {
                    moves++;
                }
            }
        }

        // If both N and M are odd, the center cell (N/2, M/2) does not need any flip
        return moves;
     }
}
