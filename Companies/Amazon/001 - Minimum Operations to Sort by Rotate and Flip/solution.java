import java.util.*;

class Solution {
    public int minSteps(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        String start = Arrays.toString(arr);
        String target = Arrays.toString(sorted);

        if (start.equals(target)) {
            return 0;
        }

        Queue<int[]> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        queue.offer(arr.clone());
        visited.add(start);
        int steps = 0;

        // BFS over array states, expanding one operation level at a time
        while (!queue.isEmpty()) {
            steps++;
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();

                int[] next1 = rotate(cur);
                String key1 = Arrays.toString(next1);
                if (key1.equals(target)) {
                    return steps;
                }
                if (!visited.contains(key1)) {
                    visited.add(key1);
                    queue.offer(next1);
                }

                int[] next2 = flip(cur);
                String key2 = Arrays.toString(next2);
                if (key2.equals(target)) {
                    return steps;
                }
                if (!visited.contains(key2)) {
                    visited.add(key2);
                    queue.offer(next2);
                }
            }
        }

        return -1;
    }

    private int[] rotate(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        for (int i = 1; i < n; i++) {
            result[i - 1] = arr[i];
        }
        result[n - 1] = arr[0];
        return result;
    }

    private int[] flip(int[] arr) {
        int[] result = arr.clone();
        int left = 0;
        int right = result.length - 1;
        while (left < right) {
            int temp = result[left];
            result[left] = result[right];
            result[right] = temp;
            left = left + 1;
            right = right - 1;
        }
        return result;
    }
}
