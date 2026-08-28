import java.util.*;
import java.math.*;

class Solution {
    public int findWinner(int[][] moves) {
        int[][] squareCounts = new int[9][9];

        for (int idx = 0; idx < moves.length; idx++) {
            int[] move = moves[idx];
            int r1 = move[0], c1 = move[1], r2 = move[2], c2 = move[3];
            List<int[]> squaresToUpdate = new ArrayList<>();

            if (r1 == r2) {
                // Horizontal edge
                int row = r1;
                int leftCol = Math.min(c1, c2);

                if (row <= 8) {
                    squaresToUpdate.add(new int[]{row, leftCol});  // Square below the edge
                }
                if (row - 1 >= 1) {
                    squaresToUpdate.add(new int[]{row - 1, leftCol});  // Square above the edge
                }
            } else {
                // Vertical edge
                int topRow = Math.min(r1, r2);
                int col = c1;

                if (col <= 8) {
                    squaresToUpdate.add(new int[]{topRow, col});  // Square right of the edge
                }
                if (col - 1 >= 1) {
                    squaresToUpdate.add(new int[]{topRow, col - 1});  // Square left of the edge
                }
            }

            for (int[] square : squaresToUpdate) {
                int r = square[0], c = square[1];
                squareCounts[r][c]++;
                if (squareCounts[r][c] == 4) {
                    return idx % 2 == 0 ? 1 : 2;
                }
            }
        }

        return 0;
    }
}
