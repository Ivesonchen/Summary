import java.util.*;
import java.math.*;

class Solution {
    public int maximizeNegativeSigns(int[] arr) {
        int count = 0;
        int sum = 0;
        // keep all negative values in ascending order
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : arr) {
            if (sum - num < 0) {
                if (!pq.isEmpty() && (pq.peek() * -1 > num)) {
                    sum = sum - num + pq.poll() * -2;
                } else {
                    sum = sum + num;
                }
            } else {
                sum -= num;
                pq.offer(num * -1);
                count++;
            }
        }
        return count;
     }
}
