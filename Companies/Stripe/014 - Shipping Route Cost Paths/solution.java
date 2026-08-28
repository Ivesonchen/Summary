import java.util.*;

class Edge {
    String to;
    String method;
    int cost;

    Edge(String to, String method, int cost) {
        this.to = to;
        this.method = method;
        this.cost = cost;
    }
}

public class Solution {
    public List<String> getShippingPaths(List<String> routes, String source, String target) {
        Map<String, List<Edge>> outMap = new HashMap<>();

        for (String route : routes) {
            String[] parts = route.split(":");
            String from = parts[0];
            String to = parts[1];
            String method = parts[2];
            int cost = Integer.parseInt(parts[3]);

            List<Edge> edges = outMap.get(from);
            if (edges == null) {
                edges = new ArrayList<>();
                outMap.put(from, edges);
            }
            edges.add(new Edge(to, method, cost));
        }

        List<String> result = new ArrayList<>();

        // Direct routes
        List<Edge> directEdges = outMap.get(source);
        if (directEdges != null) {
            for (Edge edge : directEdges) {
                if (edge.to.equals(target)) {
                    String path = source + "->" + target + ";" + edge.method + ";" + edge.cost;
                    result.add(path);
                }
            }
        }

        // One-transfer routes
        if (directEdges != null) {
            for (Edge edge1 : directEdges) {
                String mid = edge1.to;
                List<Edge> midEdges = outMap.get(mid);
                if (midEdges != null) {
                    for (Edge edge2 : midEdges) {
                        if (edge2.to.equals(target)) {
                            int totalCost = edge1.cost + edge2.cost;
                            String path = source + "->" + mid + "->" + target + ";" + edge1.method + "->" + edge2.method
                                    + ";" + totalCost;
                            result.add(path);
                        }
                    }
                }
            }
        }

        return result;
    }
}
