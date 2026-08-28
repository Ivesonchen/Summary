import java.util.*;
import java.math.*;

class Solution {
    public double calculateTikTokShoppingCost(int vouchersCount, int[] prices) {
        PriorityQueue<Double> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        // Add all prices to the heap
        for (int price : prices) {
            maxHeap.offer((double) price);
        }

        // Apply vouchers one by one to the most expensive item
        for (int i = 0; i < vouchersCount; i++) {
            double maxPrice = maxHeap.poll();
            maxHeap.offer(maxPrice / 2.0);
        }

        // Calculate total cost
        double totalCost = 0;
        while (!maxHeap.isEmpty()) {
            totalCost += maxHeap.poll();
        }

        return totalCost;

    }
}
