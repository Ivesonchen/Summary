import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> findTopKInSlidingWindow(List<Integer> nums, int k, int w) {
        int n = nums.size();
        List<List<Integer>> resultList = new ArrayList<>();
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0])); // stores (-value, index)
        
        for (int i = 0; i < n; i++) {
            maxHeap.offer(new int[]{-nums.get(i), i});
            
            if (i < w - 1) {
                continue;
            }
            
            int windowStart = i - w + 1;
            List<int[]> tempItems = new ArrayList<>();
            List<Integer> topK = new ArrayList<>();
            
            // Extract top k valid elements
            while (topK.size() < k) {
                int[] item = maxHeap.poll();
                int val = item[0];
                int idx = item[1];
                
                // Skip elements outside the window
                if (idx < windowStart) {
                    continue;
                }
                
                topK.add(-val);
                tempItems.add(new int[]{val, idx});
            }
            
            // Restore heap
            for (int[] item : tempItems) {
                maxHeap.offer(item);
            }
            
            resultList.add(topK);
        }
        
        return resultList;
    }
}
