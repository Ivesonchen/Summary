import java.util.*;
import java.math.*;

class Solution {
    public boolean[] rateLimit(int[] timestamps, int maxRequests, int windowSize) {
        boolean[] result = new boolean[timestamps.length];
        Queue<Integer> allowedRequests = new LinkedList<>();

        for (int i = 0; i < timestamps.length; i++) {
            int currentTime = timestamps[i];
            int windowStart = currentTime - windowSize + 1;

            // Remove requests outside the current window
            while (!allowedRequests.isEmpty() && allowedRequests.peek() < windowStart) {
                allowedRequests.poll();
            }

            // Check if we can allow this request
            if (allowedRequests.size() < maxRequests) {
                allowedRequests.offer(currentTime);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}
