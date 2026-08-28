import java.util.*;

class Solution {
    public int maxScore(int[][] board, int p, int K) {
        int rowCount = board.length;
        int colCount = board[0].length;
        int jumpLimit = Math.min(K, (rowCount - 1) / 2);

        int[][] nextRow = new int[colCount][jumpLimit + 1];
        for (int col = 0; col < colCount; col++) {
            Arrays.fill(nextRow[col], board[rowCount - 1][col]);
        }

        if (rowCount == 1) {
            return board[0][p];
        }

        int[][] jumpRow = null;

        // dp[col][used] is the best score after `used` jumps have already been used.
        for (int row = rowCount - 2; row >= 0; row--) {
            int[][] currentRow = new int[colCount][jumpLimit + 1];

            for (int col = 0; col < colCount; col++) {
                for (int used = 0; used <= jumpLimit; used++) {
                    int bestNext = bestOneStep(nextRow, col, used);

                    if (jumpRow != null && used < jumpLimit) {
                        bestNext = Math.max(
                            bestNext,
                            jumpRow[col][used + 1]
                        );
                    }

                    currentRow[col][used] = board[row][col] + bestNext;
                }
            }

            jumpRow = nextRow;
            nextRow = currentRow;
        }

        return nextRow[p][0];
    }

    private int bestOneStep(int[][] nextRow, int col, int used) {
        int best = nextRow[col][used];

        if (col > 0) {
            best = Math.max(best, nextRow[col - 1][used]);
        }

        if (col + 1 < nextRow.length) {
            best = Math.max(best, nextRow[col + 1][used]);
        }

        return best;
    }
}
