import java.util.*;

class Solution {
    public int findMinimumLengthSubarray(int[] arr, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int minLen = Integer.MAX_VALUE;

        for (int right = 0; right < arr.length; right++) {
            freq.put(arr[right], freq.getOrDefault(arr[right], 0) + 1);

            while (freq.size() >= k) {
                minLen = Math.min(minLen, right - left + 1);

                int leftVal = arr[left];
                int remaining = freq.get(leftVal) - 1;
                if (remaining == 0) {
                    freq.remove(leftVal);
                } else {
                    freq.put(leftVal, remaining);
                }
                left = left + 1;
            }
        }

        return minLen == Integer.MAX_VALUE ? -1 : minLen;
    }

}
