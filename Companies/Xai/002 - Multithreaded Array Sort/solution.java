import java.util.*;
import java.util.concurrent.*;

class Segment {
    int value;
    int id;
    int index;

    Segment(int value, int id, int index) {
        this.value = value;
        this.id = id;
        this.index = index;
    }
}

public class Solution {
    public int[] multiThreadSort(int[] nums, int k) {
        int n = nums.length;
        if (n == 0) {
            return new int[0];
        }

        // Calculate segment boundaries
        int[][] segments = new int[k][2];
        int baseSize = n / k;
        int remainder = n % k;
        int start = 0;

        for (int i = 0; i < k; i++) {
            int segmentSize = baseSize + (i < remainder ? 1 : 0);
            segments[i][0] = start;
            segments[i][1] = start + segmentSize;
            start = start + segmentSize;
        }

        // Sort each segment in parallel
        ExecutorService executor = Executors.newFixedThreadPool(k);
        List<Future<?>> futures = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            final int segStart = segments[i][0];
            final int segEnd = segments[i][1];

            Future<?> future = executor.submit(() -> {
                Arrays.sort(nums, segStart, segEnd);
            });
            futures.add(future);
        }

        // Wait for all tasks to complete
        for (Future<?> future : futures) {
            try {
                future.get();
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        }
        executor.shutdown();

        // K-way merge
        int[] result = new int[n];
        PriorityQueue<Segment> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.value, b.value));

        // Initialize with first element of each segment
        for (int i = 0; i < k; i++) {
            if (segments[i][0] < segments[i][1]) {
                pq.offer(new Segment(nums[segments[i][0]], i, segments[i][0]));
            }
        }

        int resultIndex = 0;
        while (!pq.isEmpty()) {
            Segment segment = pq.poll();
            result[resultIndex] = segment.value;
            resultIndex = resultIndex + 1;

            // Add next element from same segment
            int nextIndex = segment.index + 1;
            if (nextIndex < segments[segment.id][1]) {
                pq.offer(new Segment(nums[nextIndex], segment.id, nextIndex));
            }
        }

        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");

        Solution solution = new Solution();
        int[] nums = {5, 2, 3, 1, 4};
        int[] result = solution.multiThreadSort(nums, 2);
        System.out.println(Arrays.toString(result)); // Expected: [1, 2, 3, 4, 5]
    }

    private static void test2() {
        System.out.println("\n ===== Test 2 =====");

        Solution solution = new Solution();
        int[] nums = {-5, 3, -1, 3, 0, -5, 7, 2};
        int[] result = solution.multiThreadSort(nums, 1);
        System.out.println(Arrays.toString(result)); // Expected: [-5, -5, -1, 0, 2, 3, 3, 7]
    }

    private static void test3() {
        System.out.println("\n ===== Test 3 =====");

        Solution solution = new Solution();
        int[] nums = {42, -17, 33, 8, -99, 56, 0, 23, -42, 71, 19, -5, 88, 64, -31, 15, 99, -8, 3, 50, -60, 77, 12, -23,
                45, 6, -71, 38, 91, -14};
        int[] result = solution.multiThreadSort(nums, 10);
        System.out.println(Arrays.toString(result));
        // Expected: [-99, -71, -60, -42, -31, -23, -17, -14, -8, -5, 0, 3, 6, 8, 12,
        // 15, 19, 23, 33, 38, 42, 45, 50, 56, 64, 71, 77, 88, 91, 99]
    }
}
