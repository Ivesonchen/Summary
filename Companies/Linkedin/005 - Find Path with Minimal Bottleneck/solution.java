import java.util.*;
import java.math.*;

class Solution {
    public int findMinBottleneckPath(int n, int k, int[][] edges) {
        // Build adjacency list
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        int maxWeight = 0;
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            graph.get(u).add(new int[] {v, w});
            graph.get(v).add(new int[] {u, w});
            maxWeight = Math.max(maxWeight, w);
        }

        // Binary search on the maximum weight
        int left = 1, right = maxWeight;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (canReachWithMaxWeight(graph, n, k, mid)) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return result;
    }

    private boolean canReachWithMaxWeight(List<List<int[]>> graph, int n, int k, int maxWeight) {
        // BFS to check if we can reach from 1 to n using at most k edges with max weight <= maxWeight
        Queue<int[]> queue = new LinkedList<>();
        boolean[] visited = new boolean[n + 1];

        queue.offer(new int[] {1, 0}); // {node, steps}
        visited[1] = true;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int node = curr[0];
            int steps = curr[1];

            if (node == n) {
                return true;
            }

            if (steps >= k) {
                continue;
            }

            for (int[] neighbor : graph.get(node)) {
                int nextNode = neighbor[0];
                int weight = neighbor[1];

                if (!visited[nextNode] && weight <= maxWeight) {
                    visited[nextNode] = true;
                    queue.offer(new int[] {nextNode, steps + 1});
                }
            }
        }

        return false;
    }
}
