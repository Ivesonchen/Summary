import java.util.*;
import java.math.*;

class Solution {
    public int reduceGifts(List<Integer> prices, int k, int threshold) {
        int length = prices.size();

        // If the number of items in the list is less than `k`,
        // then there is no need to remove any more items.
        if (k > length) return 0;

        Collections.sort(prices, Collections.reverseOrder());
        
        int result = -1;
        int curSum = 0;

        // Initialize a window from beginning
        for (int i = 0; i < k; i++) {
            curSum += prices.get(i);
        }

        if (curSum < threshold) {
            // No need to delete any
            return 0;
        } else {
            // Remove the first element first
            result = 1;
        }

        for (int i = 1; i + k <= length; i++) {
            curSum = curSum - prices.get(i - 1) + prices.get(i + k - 1);

            if (curSum <= threshold) {
                return result;
            } else if (i + k == length) {
                // Still greater than the threshold but no more space to slide window further, return length - k + 1
                return length - k + 1;
            } else {
                result++;
            }
        }
        return result;
    }
}
