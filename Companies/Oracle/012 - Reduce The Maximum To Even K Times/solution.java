import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> largestAfterOperations(int[] nums, int k, int m) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int num : nums) {
            maxHeap.offer(num);
        }

        for (int i = 0; i < k; i++) {
            int N = maxHeap.poll();
            int reduced = N - (N % 2);
            maxHeap.offer(reduced);
        }

        List<Integer> result = new ArrayList<>(m);
        for (int i = 0; i < m; i++) {
            if (maxHeap.isEmpty()) break;
            result.add(maxHeap.poll());
        }
        return result;
    }
}
