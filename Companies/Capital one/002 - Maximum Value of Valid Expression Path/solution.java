import java.util.*;
import java.math.*;

class Solution {
    private int rows;
    private int cols;
    private char[][] grid;
    
    // dpMax[i][j]: max expression value for valid expressions that END at digit cell (i,j). 
    // Only meaningful for digit cells.
    private int[][] dpMax;
    private boolean[][] computed;

    public int maxValidExpressionPath(char[][] matrix) {
        grid = matrix;
        rows = matrix.length;
        cols = matrix[0].length;
        dpMax = new int[rows][cols];
        computed = new boolean[rows][cols];

        int result = Integer.MIN_VALUE;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (Character.isDigit(grid[i][j])) {
                    compute(i, j);
                    result = Math.max(result, dpMax[i][j]);
                }
            }
        }

        return result;
    }

    private void compute(int r, int c) {
        if (computed[r][c]) {
            return;
        }
        computed[r][c] = true;

        int digitVal = grid[r][c] - '0';
        int bestMax = digitVal;

        // look at cells that can reach (r,c) via an operator
        // an operator at (r-1,c) or (r,c-1) could connect to a digit before it
        int[][] opDirs = {{-1, 0}, {0, -1}};
        for (int[] d : opDirs) {
            int opR = r + d[0];
            int opC = c + d[1];

            if (opR < 0 || opC < 0) {
                continue;
            }
            if (Character.isDigit(grid[opR][opC])) {
                continue;
            }

            char op = grid[opR][opC];

            // the operator at (opR,opC) must be reached from a digit cell
            int[][] digitDirs = {{-1, 0}, {0, -1}};
            for (int[] dd : digitDirs) {
                int prevR = opR + dd[0];
                int prevC = opC + dd[1];

                if (prevR < 0 || prevC < 0) {
                    continue;
                }
                if (!Character.isDigit(grid[prevR][prevC])) {
                    continue;
                }

                compute(prevR, prevC);

                if (op == '+') {
                    bestMax = Math.max(bestMax, dpMax[prevR][prevC] + digitVal);
                } else {
                    bestMax = Math.max(bestMax, dpMax[prevR][prevC] - digitVal);
                }
            }
        }

        dpMax[r][c] = bestMax;
    }
}
