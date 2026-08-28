import java.util.*;
import java.math.*;

class SparseMatrix {
    private int rows;
    private int cols;

    // Store only non-zero elements: List of rows, each row is a List of [value, columnIndex]
    private List<List<int[]>> data;

    public SparseMatrix(int[][] matrix) {
        this.rows = matrix.length;
        this.cols = matrix[0].length;
        this.data = new ArrayList<>();

        for (int i = 0; i < rows; i++) {
            List<int[]> row = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] != 0) {
                    row.add(new int[] {matrix[i][j], j});
                }
            }
            data.add(row);
        }
    }

    public int[][] add(int[][] otherMatrix) {
        if (otherMatrix == null || otherMatrix.length == 0 || otherMatrix[0].length == 0) {
            return new int[0][0];
        }
        if (this.rows != otherMatrix.length || this.cols != otherMatrix[0].length) {
            return new int[0][0];
        }

        int[][] result = new int[rows][cols];

        // Add elements from this matrix
        for (int i = 0; i < rows; i++) {
            List<int[]> row = data.get(i);
            for (int[] entry : row) {
                int value = entry[0];
                int col = entry[1];
                result[i][col] = value;
            }
        }

        // Add elements from other matrix
        for (int i = 0; i < otherMatrix.length; i++) {
            for (int j = 0; j < otherMatrix[0].length; j++) {
                result[i][j] += otherMatrix[i][j];
            }
        }

        return result;
    }

    public int[][] multiply(int[][] otherMatrix) {
        if (otherMatrix == null || otherMatrix.length == 0 || otherMatrix[0].length == 0) {
            return new int[0][0];
        }
        if (this.cols != otherMatrix.length) {
            return new int[0][0];
        }

        int otherCols = otherMatrix[0].length;
        int[][] result = new int[this.rows][otherCols];

        for (int i = 0; i < rows; i++) {
            List<int[]> row = data.get(i);

            for (int[] entry : row) {
                int valueA = entry[0];
                int k = entry[1]; // column index in this matrix

                // Multiply with corresponding row in other matrix
                for (int j = 0; j < otherCols; j++) {
                    result[i][j] += valueA * otherMatrix[k][j];
                }
            }
        }

        return result;
    }
}
