import java.util.HashSet;
import java.util.Set;

class Solution {
    public int maxFrameDistinctSum(int[][] matrix, int frameSize) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int maxSum = Integer.MIN_VALUE;
        Set<Integer> distinctVals = new HashSet<>();

        for (int r = 0; r <= rows - frameSize; r = r + 1) {
            for (int c = 0; c <= cols - frameSize; c = c + 1) {
                int frameSum = computeFrameSum(matrix, r, c, frameSize);

                if (frameSum > maxSum) {
                    maxSum = frameSum;
                    distinctVals.clear();
                    collectFrameValues(matrix, r, c, frameSize, distinctVals);
                } else if (frameSum == maxSum) {
                    collectFrameValues(matrix, r, c, frameSize, distinctVals);
                }
            }
        }

        int result = 0;
        for (int val : distinctVals) {
            result = result + val;
        }

        return result;
    }

    // Sums every cell on the outer border of the frameSize x frameSize submatrix at (r, c).
    private int computeFrameSum(int[][] matrix, int r, int c, int frameSize) {
        if (frameSize == 1) {
            return matrix[r][c];
        }

        int sum = 0;
        int lastRow = r + frameSize - 1;
        int lastCol = c + frameSize - 1;

        for (int j = c; j <= lastCol; j = j + 1) {
            sum = sum + matrix[r][j];
            sum = sum + matrix[lastRow][j];
        }

        // Left and right columns, excluding the already-counted corner rows.
        for (int i = r + 1; i <= lastRow - 1; i = i + 1) {
            sum = sum + matrix[i][c];
            sum = sum + matrix[i][lastCol];
        }

        return sum;
    }

    private void collectFrameValues(int[][] matrix, int r, int c, int frameSize, Set<Integer> vals) {
        if (frameSize == 1) {
            vals.add(matrix[r][c]);
            return;
        }

        int lastRow = r + frameSize - 1;
        int lastCol = c + frameSize - 1;

        // Top and bottom rows.
        for (int j = c; j <= lastCol; j = j + 1) {
            vals.add(matrix[r][j]);
            vals.add(matrix[lastRow][j]);
        }

        // Left and right columns, excluding the already-added corner rows.
        for (int i = r + 1; i <= lastRow - 1; i = i + 1) {
            vals.add(matrix[i][c]);
            vals.add(matrix[i][lastCol]);
        }
    }
}
