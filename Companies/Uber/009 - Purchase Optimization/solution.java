import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {

    public List<Integer> findMaximumValue(List<Integer> prices, List<Integer> pos, List<Integer> amount) {
        int n = prices.size();
        int q = pos.size();

        int[] prefixSums = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            prefixSums[i] = prefixSums[i - 1] + prices.get(i - 1);
        }

        List<Integer> answer = new ArrayList<>();

        for (int j = 0; j < q; j++) {
            int leftIdx = pos.get(j) - 1;
            int targetSum = prefixSums[leftIdx] + amount.get(j);

            // Find farthest prefix index where prefixSums[idx] <= targetSum
            int low = leftIdx;
            int high = n;
            while (low < high) {
                int mid = low + (high - low + 1) / 2;
                if (prefixSums[mid] <= targetSum) {
                    low = mid;
                } else {
                    high = mid - 1;
                }
            }

            answer.add(low - leftIdx);
        }

        return answer;
    }
}
