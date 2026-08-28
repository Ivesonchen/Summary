import java.util.*;

class Solution {
    public int[] assignCars(int[][] leases) {
        int n = leases.length;

        // Sort by start time while preserving original indices
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        Arrays.sort(indices, (a, b) -> Integer.compare(leases[a][0], leases[b][0]));

        int[] result = new int[n];

        // Min-heap of [endTime, carId] tracking when each in-use car becomes free
        PriorityQueue<int[]> busyHeap = new PriorityQueue<>(
            (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1])
        );
        
        TreeSet<Integer> availableCars = new TreeSet<>();
        int nextCarId = 1;

        for (int idx : indices) {
            int start = leases[idx][0];
            int end = leases[idx][1];

            // Release all cars whose lease ends at or before the current start
            while (!busyHeap.isEmpty() && busyHeap.peek()[0] <= start) {
                int[] freed = busyHeap.poll();
                availableCars.add(freed[1]);
            }

            int carId;
            if (!availableCars.isEmpty()) {
                carId = availableCars.first();
                availableCars.remove(carId);
            } else {
                carId = nextCarId;
                nextCarId++;
            }

            result[idx] = carId;
            busyHeap.offer(new int[]{end, carId});
        }

        return result;
    }
}
