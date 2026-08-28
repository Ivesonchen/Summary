import java.util.*;
import java.math.*;

class Edge {
    int next;
    int weight;

    Edge(int next, int weight) {
        this.next = next;
        this.weight = weight;
    }
}

class Solution {
    public int maxMultiplierProduct(int n, List<List<Integer>> edges, int start, int end) {
        // Build adjacency list: graph[u] = list of (v, w) edges
        List<Edge>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (List<Integer> edge : edges) {
            int u = edge.get(0);
            int v = edge.get(1);
            int w = edge.get(2);
            graph[u].add(new Edge(v, w));
        }
        double maxProd = dfs(start, end, graph, new HashSet<>());
        return maxProd != -1 ? (int) maxProd : -1;
    }

    private double dfs(int curr, int end, List<Edge>[] graph, Set<Integer> visited) {
        // If we've reached the end node, return multiplicative identity (1)
        if (curr == end) {
            return 1.0;
        }
        visited.add(curr);
        double bestProd = -1.0;

        for (Edge edge : graph[curr]) {
            if (!visited.contains(edge.next)) {
                double productDownstream = dfs(edge.next, end, graph, visited);
                if (productDownstream != -1) {
                    // Multiply current edge weight by best downstream product
                    bestProd = Math.max(bestProd, edge.weight * productDownstream);
                }
            }
        }
        visited.remove(curr);  // Backtrack
        return bestProd;
    }
}
