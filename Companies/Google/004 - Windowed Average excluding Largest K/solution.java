import java.util.*;

class Solution {
        public List<Double> SlidingWindowAverage(int[] nums, int windowSize, int k) {
        List<Double> result = new ArrayList<>();
        if (nums == null || nums.length < windowSize || k < 0 || k >= windowSize) {
            return result;
        }

        int n = nums.length;
        long windowSum = 0L;

        // Multiset of values in the current window
        TreeMap<Integer, Integer> freq = new TreeMap<>();

        int left = 0;
        for (int right = 0; right < n; right++) {
            int x = nums[right];

            // Add new element into window
            windowSum += x;
            freq.put(x, freq.getOrDefault(x, 0) + 1);

            // When we have a full window [left, right]
            if (right - left + 1 == windowSize) {
                // Compute sum of largest k values in this window
                long sumLargestK = 0L;
                if (k > 0) {
                    int remaining = k;
                    for (int value : freq.descendingKeySet()) {
                        if (remaining == 0) {
                            break;
                        }
                        int count = freq.get(value);
                        int use = Math.min(remaining, count);
                        sumLargestK += (long) value * use;
                        remaining -= use;
                    }
                }

                double avg = (double) (windowSum - sumLargestK) / (windowSize - k);
                result.add(avg);

                // Remove outgoing element
                int outgoing = nums[left];
                windowSum -= outgoing;
                int cnt = freq.get(outgoing);
                if (cnt == 1) {
                    freq.remove(outgoing);
                } else {
                    freq.put(outgoing, cnt - 1);
                }
                left++;
            }
        }

        return result;
    }
}
