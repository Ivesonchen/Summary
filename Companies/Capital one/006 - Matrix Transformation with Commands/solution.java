import java.util.*;
import java.math.*;

class Solution {
    public int[][] matrixTransformationWithCommands(int[][] matrix, String[] commands) {
        for (String cmd : commands) {
            String[] parts = cmd.split(" ");
            String action = parts[0];

            if (action.equals("reverseRow")) {
                int row = Integer.parseInt(parts[1]);
                reverseRow(matrix, row);
            } else if (action.equals("swap")) {
                int r1 = Integer.parseInt(parts[1]);
                int r2 = Integer.parseInt(parts[2]);
                swapRows(matrix, r1, r2);
            } else if (action.equals("rotate")) {
                matrix = rotateClockwise(matrix);
            }
        }

        return matrix;
    }

    private void reverseRow(int[][] matrix, int row) {
        int left = 0;
        int right = matrix[row].length - 1;

        while (left < right) {
            int temp = matrix[row][left];
            matrix[row][left] = matrix[row][right];
            matrix[row][right] = temp;
            left = left + 1;
            right = right - 1;
        }
    }

    private void swapRows(int[][] matrix, int r1, int r2) {
        int[] temp = matrix[r1];
        matrix[r1] = matrix[r2];
        matrix[r2] = temp;
    }

    private int[][] rotateClockwise(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] rotated = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rotated[j][rows - 1 - i] = matrix[i][j];
            }
        }

        return rotated;
    }
}
