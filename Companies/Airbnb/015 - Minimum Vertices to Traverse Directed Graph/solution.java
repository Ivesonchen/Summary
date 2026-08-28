import java.util.*;
import java.math.*;

class Solution {
    public int minStartPoints(int n, int[][] edges) {
        // Build graph and reverse graph
        List<List<Integer>> graph = new ArrayList<>(n);
        List<List<Integer>> reverseGraph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
            reverseGraph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            reverseGraph.get(edge[1]).add(edge[0]);
        }

        // Order by finish time
        boolean[] visited = new boolean[n];
        Deque<Integer> finishOrder = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (!visited[i])
                dfsFinishOrder(i, graph, visited, finishOrder);
        }

        // Assign components on reverse graph
        int[] componentId = new int[n];
        Arrays.fill(componentId, -1);
        boolean[] visitedReverse = new boolean[n];
        int componentCount = 0;
        while (!finishOrder.isEmpty()) {
            int node = finishOrder.pop();
            if (!visitedReverse[node]) {
                dfsAssignComponent(node, reverseGraph, componentCount, componentId, visitedReverse);
                componentCount++;
            }
        }

        if (componentCount == 1)
            return 1; // Entire graph is one SCC

        // Build indegree on condensed DAG
        int[] indegree = new int[componentCount];
        for (int u = 0; u < n; u++) {
            for (int v : graph.get(u)) {
                if (componentId[u] != componentId[v])
                    indegree[componentId[v]]++;
            }
        }

        int minStartPoints = 0;
        for (int i = 0; i < componentCount; i++) {
            if (indegree[i] == 0)
                minStartPoints++;
        }
        return minStartPoints;
    }

    // DFS on graph: push by finish time
    private void dfsFinishOrder(int node, List<List<Integer>> graph, boolean[] visited, Deque<Integer> finishOrder) {
        visited[node] = true;
        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor])
                dfsFinishOrder(neighbor, graph, visited, finishOrder);
        }
        finishOrder.push(node);
    }

    // DFS on reverse graph: assign component id
    private void dfsAssignComponent(int node, List<List<Integer>> reverseGraph, int id, int[] componentId,
            boolean[] visitedReverse) {
        visitedReverse[node] = true;
        componentId[node] = id;
        for (int neighbor : reverseGraph.get(node)) {
            if (!visitedReverse[neighbor])
                dfsAssignComponent(neighbor, reverseGraph, id, componentId, visitedReverse);
        }
    }
}
