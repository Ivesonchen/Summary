import java.util.*;

public class Solution {
    public List<List<Integer>> rearrangeHouses(List<List<Integer>> houses) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (List<Integer> row : houses) {
            for (int value : row) {
                freqMap.put(value, freqMap.getOrDefault(value, 0) + 1);
            }
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            pq.add(new int[] { entry.getKey(), entry.getValue() });
        }
        
        // Determine the maximum number of columns among all rows.
        int maxCol = 0;
        for (List<Integer> row : houses) {
            maxCol = Math.max(maxCol, row.size());
        }

        int[] curr = pq.remove();
        
        for (int j = 0; j < maxCol; j++) {
            for (List<Integer> row : houses) {
                if (j >= row.size()) {
                    continue;
                }
                // If the current frequency count is exhausted, fetch the next element from the queue.
                if (curr[1] == 0) {
                    curr = pq.remove();
                }
                // Replace the value at column j with the current most frequent number.
                row.set(j, curr[0]);
                curr[1]--;
            }
        }
        
        for (List<Integer> row : houses) {
            Collections.sort(row);
        }

        return houses;
    }
}
