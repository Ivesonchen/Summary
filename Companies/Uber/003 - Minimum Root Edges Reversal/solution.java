import java.util.*;

class Solution {
    public int minimumReversal(int n, int[] from, int[] to) {
        List<int[]>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < from.length; i++) {
            int u = from[i];
            int v = to[i];
            adj[u].add(new int[]{v, 0}); // original u→v: no reversal if u is parent
            adj[v].add(new int[]{u, 1}); // original u→v: reversal needed if v is parent
        }

        int[] dp = new int[n + 1];
        int[] parentNode = new int[n + 1];
        int[] parentCost = new int[n + 1];
        boolean[] visited = new boolean[n + 1];
        List<Integer> order = new ArrayList<>();

        Arrays.fill(parentNode, -1);
        visited[1] = true;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);

        // Iterative DFS to record tree structure
        while (!stack.isEmpty()) {
            int node = stack.pop();
            order.add(node);
            for (int[] entry : adj[node]) {
                int neighbor = entry[0];
                int cost = entry[1];
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    parentNode[neighbor] = node;
                    parentCost[neighbor] = cost;
                    stack.push(neighbor);
                }
            }
        }

        for (int i = 2; i <= n; i++) {
            dp[1] += parentCost[i];
        }

        // Rerooting
        for (int node : order) {
            for (int[] entry : adj[node]) {
                int neighbor = entry[0];
                int cost = entry[1];
                if (parentNode[neighbor] == node) {
                    dp[neighbor] = dp[node] + (cost == 0 ? 1 : -1);
                }
            }
        }

        int minReversals = Integer.MAX_VALUE;
        for (int i = 1; i <= n; i++) {
            minReversals = Math.min(minReversals, dp[i]);
        }

        return minReversals;
    }

}
