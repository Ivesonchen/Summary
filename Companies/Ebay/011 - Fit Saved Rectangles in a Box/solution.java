import java.util.*;

class Solution {
    public boolean[] processOperations(int[][] operations) {
        int queryCount = 0;
        for (int[] op : operations) {
            if (op[0] == 1) {
                queryCount = queryCount + 1;
            }
        }

        boolean[] results = new boolean[queryCount];
        int maxSmallSide = 0;
        int maxLargeSide = 0;
        int writeIndex = 0;

        for (int[] op : operations) {
            int small = Math.min(op[1], op[2]);
            int large = Math.max(op[1], op[2]);

            if (op[0] == 0) {
                maxSmallSide = Math.max(maxSmallSide, small);
                maxLargeSide = Math.max(maxLargeSide, large);
            } else {
                boolean fits = maxSmallSide <= small && maxLargeSide <= large;
                results[writeIndex] = fits;
                writeIndex = writeIndex + 1;
            }
        }

        return results;
    }
}
