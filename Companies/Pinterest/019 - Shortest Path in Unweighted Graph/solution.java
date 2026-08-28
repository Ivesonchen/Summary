import java.util.*;
import java.math.*;

class Solution {
    public int shortestDistance(int n, int[][] edges, int source, int target) {
        if (source == target) {
                return 0;
            }
            
            List<List<Integer>> graph = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                graph.add(new ArrayList<>());
            }
            for (int[] e : edges) {
                graph.get(e[0]).add(e[1]);
                graph.get(e[1]).add(e[0]);
            }
            
            boolean[] visited = new boolean[n];
            Queue<Integer> queue = new LinkedList<>();
            
            queue.offer(source);
            visited[source] = true;
            
            int distance = 0;
            while (!queue.isEmpty()) {
                int size = queue.size();
                distance++;
                
                for (int i = 0; i < size; i++) {
                    int current = queue.poll();
                    
                    for (int neighbor : graph.get(current)) {
                        if (neighbor == target) {
                            return distance;
                        }
                        
                        if (!visited[neighbor]) {
                            visited[neighbor] = true;
                            queue.offer(neighbor);
                        }
                    }
                }
            }
            
            return -1;
    }
}
