import java.util.*;
import java.math.*;

class Solution {
    public int findTiles(int M, int N) {
        // The maximum side length if we look only at total area
        long totalArea = (long) M + 4L * N;
        int maxK = (int) Math.floor(Math.sqrt(totalArea));

        // Go down from maxK until we find a feasible k
        for (int k = maxK; k >= 1; k--) {
            if (canFill(k, M, N)) {
                return k;
            }
        }
        // If even k=1 is not possible, answer is 0
        return 0;
    }

    private boolean canFill(int k, int M, int N) {
        long area = 1L * k * k;

        // If we can fill it entirely with 1×1 tiles
        if (area <= M) {
            return true;
        }

        // Otherwise, how many cells must 2×2 tiles fill?
        long leftover = area - M;
        long max2x2 = Math.min((long)N, (long)(k/2) * (k/2));

        // Each 2×2 covers 4 cells
        return 4L * max2x2 >= leftover;
    }
}
