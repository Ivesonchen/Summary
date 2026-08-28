import java.util.*;
import java.math.*;

class Solution {
    public List<String> loadFactorCalc(List<String> serviceList, String entryPoint) {
        // Build the graph: map each service to its list of dependencies.
        Map<String, List<String>> graph = new HashMap<>();
        for (String s : serviceList) {
            String[] parts = s.split("=");
            String name = parts[0];
            graph.put(name, new ArrayList<>());
        }

        for (String s : serviceList) {
            String[] parts = s.split("=");
            String name = parts[0];
            String deps = parts.length > 1 ? parts[1] : "";
            if (!deps.isEmpty()) {
                String[] depArray = deps.split(",");
                for (String dep : depArray) {
                    if (graph.containsKey(dep)) {  // ignore non-existent dependency references
                        graph.get(name).add(dep);
                    }
                }
            }
        }

        // Initialize a dictionary to hold the load factor (number of distinct paths) for each service.
        Map<String, Integer> dp = new HashMap<>();
        dp.put(entryPoint, 1);

        // First, determine which services are reachable from the entryPoint.
        Set<String> reachable = new HashSet<>();
        Stack<String> stack = new Stack<>();
        stack.push(entryPoint);
        while (!stack.isEmpty()) {
            String node = stack.pop();
            if (reachable.contains(node)) {
                continue;
            }
            reachable.add(node);
            for (String dep : graph.getOrDefault(node, new ArrayList<>())) {
                stack.push(dep);
            }
        }

        // Compute the indegree (number of incoming edges) for each reachable node.
        Map<String, Integer> indegree = new HashMap<>();
        for (String node : reachable) {
            indegree.put(node, 0);
        }
        for (String node : reachable) {
            for (String dep : graph.getOrDefault(node, new ArrayList<>())) {
                if (reachable.contains(dep)) {
                    indegree.put(dep, indegree.get(dep) + 1);
                }
            }
        }

        // Use a topological sort to propagate load factors along the DAG.
        Queue<String> queue = new LinkedList<>();
        for (String node : reachable) {
            if (indegree.get(node) == 0) {
                queue.add(node);
            }
        }
        while (!queue.isEmpty()) {
            String node = queue.poll();
            for (String dep : graph.getOrDefault(node, new ArrayList<>())) {
                if (reachable.contains(dep)) {
                    dp.put(dep, dp.getOrDefault(dep, 0) + dp.get(node));
                    indegree.put(dep, indegree.get(dep) - 1);
                    if (indegree.get(dep) == 0) {
                        queue.add(dep);
                    }
                }
            }
        }

        List<String> result = new ArrayList<>();
        List<String> sortedReachable = new ArrayList<>(reachable);
        Collections.sort(sortedReachable);
        for (String service : sortedReachable) {
            result.add(service + "*" + dp.getOrDefault(service, 0));
        }
        return result;
    }
}
