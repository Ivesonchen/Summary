import java.util.*;
import java.math.*;

class Node {
    String name;
    int reward;
    Map<String, Integer> neighbors;
    long maxScore;

    Node(String name, int reward) {
        this.name = name;
        this.reward = reward;
        this.neighbors = new HashMap<>();
        this.maxScore = Long.MIN_VALUE;
    }
}

class Solution {
    public List<String> findMaxScorePath(String[][] routes, String[][] checkpoints) {
        Map<String, Node> graph = new HashMap<>();
        Map<String, Integer> indegree = new HashMap<>();

        // Build nodes with rewards
        for (String[] checkpoint : checkpoints) {
            String name = checkpoint[0];
            int reward = Integer.parseInt(checkpoint[1]);

            graph.put(name, new Node(name, reward));
            indegree.put(name, 0);
        }

        // Build edges and calculate indegrees
        for (String[] route : routes) {
            String from = route[0], to = route[2];
            int cost = Integer.parseInt(route[1]);

            if (!graph.containsKey(from)) {
                graph.put(from, new Node(from, 0));
                indegree.put(from, 0);
            }
            if (!graph.containsKey(to)) {
                graph.put(to, new Node(to, 0));
                indegree.put(to, 0);
            }

            graph.get(from).neighbors.put(to, cost);
            indegree.put(to, indegree.get(to) + 1);
        }

        graph.get("START").maxScore = graph.get("START").reward;

        // Topological sort with DP
        Map<String, String> parent = new HashMap<>();
        Queue<Node> queue = new LinkedList<>();

        for (String name : indegree.keySet()) {
            if (indegree.get(name) == 0) {
                queue.offer(graph.get(name));
            }
        }

        String bestEnd = null;
        long bestScore = Long.MIN_VALUE;

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            // Check if this is an END node and update best
            if (current.name.startsWith("END_") && current.maxScore > bestScore) {
                bestScore = current.maxScore;
                bestEnd = current.name;
            }

            // Process neighbors
            for (String nextName : current.neighbors.keySet()) {
                Node next = graph.get(nextName);
                int cost = current.neighbors.get(nextName);

                if (current.maxScore != Long.MIN_VALUE) {
                    long newScore = current.maxScore - cost + next.reward;
                    if (newScore > next.maxScore) {
                        next.maxScore = newScore;
                        parent.put(nextName, current.name);
                    }
                }

                indegree.put(nextName, indegree.get(nextName) - 1);
                if (indegree.get(nextName) == 0) {
                    queue.offer(next);
                }
            }
        }

        // Reconstruct path
        List<String> path = new ArrayList<>();
        String current = bestEnd;
        while (current != null) {
            path.add(current);
            current = parent.get(current);
        }
        Collections.reverse(path);

        return path;
    }
}
