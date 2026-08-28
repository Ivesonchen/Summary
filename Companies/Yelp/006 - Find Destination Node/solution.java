import java.util.*;
import java.math.*;

class Solution {
    public String findDestination(String[][] edges, String start) {
        Map<String, String> graph = new HashMap<>();
        for (String[] edge : edges) {
            graph.put(edge[0], edge[1]);
        }

        String current = start;
        while (graph.containsKey(current)) {
            current = graph.get(current);
        }
        
        return current;
    }
}
