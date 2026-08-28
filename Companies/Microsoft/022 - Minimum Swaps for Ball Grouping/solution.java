import java.util.*;
import java.math.*;

class Solution {
    public int minSwapsToGroupR(String balls) {
        List<Integer> redIndices = new ArrayList<>();

        for (int i = 0; i < balls.length(); i++) {
            if (balls.charAt(i) == 'R') {
                redIndices.add(i);
            }
        }

        int countR = redIndices.size();
        // If there are no red balls, no swap is needed.
        if (countR == 0) {
            return 0;
        }
        // A single red ball is not valid for grouping.
        if (countR == 1) {
            return 0;
        }

        // Find the median of red ball positions.
        int m = countR / 2;
        int median = redIndices.get(m);
        int swaps = 0;

        // For each red ball, calculate the distance from the target position in a contiguous block.
        // The target for the i-th red ball is (median - m + i)
        for (int i = 0; i < countR; i++) {
            int target = median - m + i;
            swaps += Math.abs(redIndices.get(i) - target);
        }

        return swaps;
    }
}
