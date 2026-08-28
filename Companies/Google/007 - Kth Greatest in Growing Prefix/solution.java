import java.util.*;

class Solution {
    public int[] getGreatestElements(int[] arr, int k) {
        int n = arr.length;
        int[] result = new int[n - k + 1];

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            minHeap.offer(arr[i]);

            if (minHeap.size() > k) {
                minHeap.poll();
            }

            if (i + 1 >= k) {
                result[i + 1 - k] = minHeap.peek();
            }
        }

        return result;
    }
}
