import java.util.*;
import java.math.*;

class Solution {
    public int getMinAdjustments(int[] scores, int k) {
        int maxScore = getMaxScore(scores);

        if (maxScore <= 0) {
            return 1;
        }

        int positiveCount = 0;
        for (int score : scores) {
            if (score > 0)
                positiveCount++;
        }

        if (k < positiveCount) {
            return -1;
        }

        int left = 1, right = maxScore;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (canAdjustWithX(scores, k, mid)) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return result;
    }

    private boolean canAdjustWithX(int[] scores, int k, int x) {
        long totalAdjustments = 0;

        for (int score : scores) {
            if (score > 0) {
                totalAdjustments += (score + x - 1) / x;
                if (totalAdjustments > k) {
                    return false;
                }
            }
        }

        return totalAdjustments <= k;
    }

    private int getMaxScore(int[] scores) {
        int max = 0;
        for (int score : scores) {
            max = Math.max(max, score);
        }
        return max;
    }
}
