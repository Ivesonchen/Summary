import java.util.*;

public class Solution {
    public List<String> rankVehicles(List<List<String>> events) {
        Map<String, Map<String, List<String>>> graphs = new HashMap<>(); // chunkId -> fromVehicle -> list of toVehicles
        Map<String, Map<String, List<String>>> reverseGraphs = new HashMap<>(); // chunkId -> toVehicle -> list of fromVehicles
        Map<String, Map<String, Integer>> outDegrees = new HashMap<>(); // chunkId -> vehicle -> outgoing edge count
        Set<String> allVehicles = new HashSet<>(); // all vehicle IDs seen in events

        for (List<String> event : events) {
            String from = event.get(0);
            String to = event.get(2);
            String[] chunks = event.get(1).split(" ");

            allVehicles.add(from);
            allVehicles.add(to);

            for (String chunk : chunks) {
                if (!graphs.containsKey(chunk)) {
                    graphs.put(chunk, new HashMap<>());
                }
                if (!reverseGraphs.containsKey(chunk)) {
                    reverseGraphs.put(chunk, new HashMap<>());
                }
                if (!outDegrees.containsKey(chunk)) {
                    outDegrees.put(chunk, new HashMap<>());
                }

                Map<String, List<String>> graph = graphs.get(chunk);
                Map<String, List<String>> reverse = reverseGraphs.get(chunk);
                Map<String, Integer> degree = outDegrees.get(chunk);

                if (!graph.containsKey(from)) {
                    graph.put(from, new ArrayList<>());
                }
                graph.get(from).add(to);

                if (!reverse.containsKey(to)) {
                    reverse.put(to, new ArrayList<>());
                }
                reverse.get(to).add(from);

                degree.put(from, degree.getOrDefault(from, 0) + 1);

                if (!graph.containsKey(to)) {
                    graph.put(to, new ArrayList<>());
                }
                if (!reverse.containsKey(from)) {
                    reverse.put(from, new ArrayList<>());
                }
                if (!degree.containsKey(to)) {
                    degree.put(to, 0);
                }
            }
        }

        Map<String, Integer> scores = new HashMap<>();
        for (String vehicle : allVehicles) {
            scores.put(vehicle, 0);
        }

        // Process each chunk with Dynamic Programming + reverse topological sort
        for (String chunk : graphs.keySet()) {
            Map<String, List<String>> reverse = reverseGraphs.get(chunk);
            Map<String, Integer> degree = outDegrees.get(chunk);
            Map<String, Integer> dp = new HashMap<>();
            Queue<String> queue = new LinkedList<>();

            for (String node : degree.keySet()) {
                dp.put(node, 0);
                if (degree.get(node) == 0) {
                    queue.offer(node);
                }
            }

            while (!queue.isEmpty()) {
                String curr = queue.poll();

                if (!reverse.containsKey(curr)) {
                    continue;
                }

                for (String parent : reverse.get(curr)) {
                    // parent->curr contributes: 1 (direct) + dp[curr] (indirect)
                    dp.put(parent, dp.get(parent) + 1 + dp.get(curr));

                    int newDegree = degree.get(parent) - 1;
                    degree.put(parent, newDegree);

                    if (newDegree == 0) {
                        queue.offer(parent);
                    }
                }
            }

            for (String node : dp.keySet()) {
                scores.put(node, scores.get(node) + dp.get(node) * 10);
            }
        }

        List<String> result = new ArrayList<>();
        for (String vehicle : allVehicles) {
            if (!vehicle.equals("server")) {
                result.add(vehicle);
            }
        }

        result.sort((a, b) -> {
            int diff = scores.get(b) - scores.get(a);
            if (diff != 0) {
                return diff;
            }
            return a.compareTo(b);
        });

        return result;
    }
}
