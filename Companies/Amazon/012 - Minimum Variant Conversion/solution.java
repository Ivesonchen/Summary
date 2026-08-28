import java.util.*;

class Solution {
    public int minConversionCost(int[] product, int k) {
        int n = product.length;
        int winCount = n - k + 1;

        TreeSet<Integer> liveOnes = new TreeSet<>();
        for (int i = 0; i < n; i++) {
            if (product[i] == 1) {
                liveOnes.add(i);
            }
        }

        if (liveOnes.isEmpty()) {
            return 0;
        }

        int[] winSum = new int[winCount];
        List<Set<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= k; i++) {
            buckets.add(new LinkedHashSet<>());
        }

        int curSum = 0;
        for (int i = 0; i < k; i++) {
            curSum += product[i];
        }
        winSum[0] = curSum;
        buckets.get(curSum).add(0);

        for (int start = 1; start < winCount; start++) {
            curSum = curSum - product[start - 1] + product[start + k - 1];
            winSum[start] = curSum;
            buckets.get(curSum).add(start);
        }

        int totalCost = 0;

        while (!liveOnes.isEmpty()) {
            // Find lowest positive window sum
            int minCost = 0;
            for (int c = 1; c <= k; c++) {
                if (!buckets.get(c).isEmpty()) {
                    minCost = c;
                    break;
                }
            }

            int selectedStart = buckets.get(minCost).iterator().next();
            int targetIndex = liveOnes.ceiling(selectedStart);

            totalCost += minCost;
            liveOnes.remove(targetIndex);
            product[targetIndex] = 0;

            // Update all windows that contain the cleared index
            int leftBound = Math.max(0, targetIndex - k + 1);
            int rightBound = Math.min(targetIndex, winCount - 1);

            for (int start = leftBound; start <= rightBound; start++) {
                int oldSum = winSum[start];
                buckets.get(oldSum).remove(start);
                winSum[start] = oldSum - 1;
                buckets.get(oldSum - 1).add(start);
            }
        }

        return totalCost;
    }
}
