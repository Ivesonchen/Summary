import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> process(List<Integer> orders) {
        List<Integer> extendedOrders = new ArrayList<>();
        extendedOrders.add(Integer.MIN_VALUE);
        extendedOrders.addAll(orders);
        extendedOrders.add(Integer.MIN_VALUE);

        // Map to store each order's left and right neighbors
        Map<Integer, int[]> neighbors = new HashMap<>();

        // Initialize neighbors and identify initially eligible orders
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int i = 1; i < extendedOrders.size() - 1; i++) {
            int current = extendedOrders.get(i);
            int left = extendedOrders.get(i - 1);
            int right = extendedOrders.get(i + 1);

            neighbors.put(current, new int[]{left, right});
            if (current > left && current > right) {
                heap.offer(current);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!heap.isEmpty()) {
            int order = heap.poll();
            // If the order has already been processed, skip
            if (!neighbors.containsKey(order)) continue;

            result.add(order);
            int left = neighbors.get(order)[0];
            int right = neighbors.get(order)[1];

            // Update the right neighbor of the left order
            if (left != Integer.MIN_VALUE) {
                neighbors.get(left)[1] = right;
                if (neighbors.containsKey(left)) {
                    if (left > neighbors.get(left)[0] && left > neighbors.get(left)[1]) {
                        heap.offer(left);
                    }
                }
            }

            // Update the left neighbor of the right order
            if (right != Integer.MIN_VALUE) {
                neighbors.get(right)[0] = left;

                if (neighbors.containsKey(right)) {
                    if (right > neighbors.get(right)[0] && right > neighbors.get(right)[1]) {
                        heap.offer(right);
                    }
                }
            }

            // Remove the processed order from neighbors
            neighbors.remove(order);
        }

        return result;
    }
}
