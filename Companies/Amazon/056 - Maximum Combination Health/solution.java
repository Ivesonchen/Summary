import java.util.*;
import java.math.*;

class Solution {
    public int getMaximumSum(int[] health, int[] serverType, int k) {
        // Create a map to hold the sum of health values for each server type
        Map<Integer, Integer> typeHealthMap = new HashMap<>();

        // Calculate the total health for each server type
        for (int i = 0; i < health.length; i++) {
            typeHealthMap.put(serverType[i], typeHealthMap.getOrDefault(serverType[i], 0) + health[i]);
        }

        // Use a priority queue to get the top k maximum sums
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.addAll(typeHealthMap.values());

        // Sum the top k health values
        int maxSum = 0;
        for (int i = 0; i < k && !maxHeap.isEmpty(); i++) {
            maxSum += maxHeap.poll();
        }

        return maxSum;

     }
}
