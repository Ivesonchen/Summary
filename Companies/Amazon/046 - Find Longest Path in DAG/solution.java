import java.util.*;
import java.math.*;

class Solution {
    public List<String> longestPath(String[][] edges) {
        if (edges.length == 0) {
            return new ArrayList<>();
        }

        Map<String, Set<String>> graph = new HashMap<>();
        Set<String> hasIndegree = new HashSet<>();

        // Build the graph and track nodes with in-degrees
        for (String[] edge : edges) {
            String from = edge[0], to = edge[1];
            if (!graph.containsKey(from)) {
                graph.put(from, new HashSet<>());
            }
            graph.get(from).add(to);
            hasIndegree.add(to);
        }

        // Determine nodes with no in-degrees (starting nodes) and no out-degrees (ending nodes)
        Set<String> startNodes = new HashSet<>();
        Set<String> endNodes = new HashSet<>();
        for (String node : graph.keySet()) {
            if (!hasIndegree.contains(node)) {
                startNodes.add(node);
            }
        }
        for (String node : hasIndegree) {
            if (!graph.containsKey(node)) {
                endNodes.add(node);
            }
        }

        Map<String, Integer> memo = new HashMap<>();
        Map<String, String> path = new HashMap<>();
        for (String end : endNodes) {
            memo.put(end, 1);
            path.put(end, null);
        }

        String bestStart = null;
        int longestPathLength = 0;

        // Find the longest path starting from any of the starting nodes
        for (String node : startNodes) {
            int currentLength = dfs(node, graph, memo, path);
            if (currentLength > longestPathLength) {
                bestStart = node;
                longestPathLength = currentLength;
            }
        }

        // Construct the path from the starting point
        List<String> result = new ArrayList<>();
        while (bestStart != null) {
            result.add(bestStart);
            bestStart = path.get(bestStart);
        }

        return result;
    }

    private int dfs(String node, Map<String, Set<String>> graph, Map<String, Integer> memo, Map<String, String> path) {
        if (memo.containsKey(node)) {
            return memo.get(node);
        }

        int longest = 1;
        if (graph.containsKey(node)) {
            for (String neighbor : graph.get(node)) {
                int currentLength = dfs(neighbor, graph, memo, path) + 1;
                if (currentLength > longest) {
                    path.put(node, neighbor);
                    longest = currentLength;
                }
            }
        }

        memo.put(node, longest);
        return longest;
    }
}
