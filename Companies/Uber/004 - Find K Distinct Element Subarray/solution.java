import java.util.*;

class Solution {
    public int shortestSubarrayWithKDistinct(int[] arr, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        int left = 0;
        int best = Integer.MAX_VALUE;

        for (int right = 0; right < arr.length; right++) {
            count.put(arr[right], count.getOrDefault(arr[right], 0) + 1);

            // Shrink from the left whenever the window meets the requirement.
            while (count.size() >= k) {
                best = Math.min(best, right - left + 1);
                int leftVal = arr[left];
                int leftCount = count.get(leftVal) - 1;
                if (leftCount == 0) {
                    count.remove(leftVal);
                } else {
                    count.put(leftVal, leftCount);
                }
                left = left + 1;
            }
        }

        return best == Integer.MAX_VALUE ? -1 : best;
    }

}
