import java.util.*;
import java.math.*;

class Solution {
    public List<List<String>> resolvePrivileges(int n, List<List<Integer>> grants, List<List<String>> allowedList, List<List<String>> disallowedList) {
        // Construct adjacency list, mapping each node to its adjacent nodes
        Map<Integer, List<Integer>> graph = new HashMap<>();
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }
        for (List<Integer> grant : grants) {
            int frm = grant.get(0), to = grant.get(1);
            graph.get(frm).add(to);
            indegree[to]++;
        }

        // Initialize privilege sets
        List<Set<String>> allowedSets = new ArrayList<>();
        for (List<String> list : allowedList) {
            allowedSets.add(new HashSet<>(list));
        }
        List<Set<String>> disallowedSets = new ArrayList<>();
        for (List<String> list : disallowedList) {
            disallowedSets.add(new HashSet<>(list));
        }

        // Topological sort
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }
        List<Integer> topoOrder = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            topoOrder.add(node);
            for (int neighbor : graph.get(node)) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        // Propagate allowed privileges
        for (int node : topoOrder) {
            for (int neighbor : graph.get(node)) {
                // Inherit privileges from node to neighbor
                allowedSets.get(neighbor).addAll(allowedSets.get(node));
                // Update disallowed privileges from node to neighbor
                disallowedSets.get(neighbor).addAll(disallowedSets.get(node));
            }
        }

        // Apply disallowed privileges
        List<List<String>> answer = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Set<String> finalPrivs = new TreeSet<>(allowedSets.get(i));
            finalPrivs.removeAll(disallowedSets.get(i));
            answer.add(new ArrayList<>(finalPrivs));
        }
        return answer;
    }
}
