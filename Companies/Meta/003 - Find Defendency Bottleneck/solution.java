import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> findBottlenecks(int n, int[][] edges) {
        // Build adjacency list and calculate in-degrees
        List<List<Integer>> graph = new ArrayList<>();
        int[] inDegree = new int[n];
        
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            graph.get(u).add(v);
            inDegree[v]++;
        }
        
        // Initialize queue with tasks that have no dependencies
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }
        
        List<Integer> bottlenecks = new ArrayList<>();
        
        // Simulate execution time step by time step
        while (!queue.isEmpty()) {
            int currentLevelSize = queue.size();
            
            // If exactly one task is ready at this time step, it's a bottleneck
            if (currentLevelSize == 1) {
                bottlenecks.add(queue.peek());
            }
            
            // Process all tasks at current time step
            for (int i = 0; i < currentLevelSize; i++) {
                int task = queue.poll();
                
                // Update dependencies for all dependent tasks
                for (int dependent : graph.get(task)) {
                    inDegree[dependent]--;
                    if (inDegree[dependent] == 0) {
                        queue.offer(dependent);
                    }
                }
            }
        }
        
        return bottlenecks;
    }
}
