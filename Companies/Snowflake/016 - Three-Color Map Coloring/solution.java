import java.util.*;
import java.math.*;

class Solution {
    public boolean threeColor(List<String> locations, List<List<String>> adjacencies) {
        // Construct adjacency list, mapping each node to its adjacent nodes
        Map<String, List<String>> neighbors = new HashMap<>();
        for (String loc : locations) {
            neighbors.put(loc, new ArrayList<>());
        }
        for (List<String> edge : adjacencies) {
            String u = edge.get(0), v = edge.get(1);
            neighbors.get(u).add(v);
            neighbors.get(v).add(u);
        }

        Map<String, String> colors = new HashMap<>();
        return backtrack(0, colors, locations, neighbors);
    }

    private boolean backtrack(int idx, Map<String, String> colors,
                              List<String> locations,
                              Map<String, List<String>> neighbors) {
        // If all nodes have been colored, return true
        if (idx == locations.size()) {
            return true;
        }

        String loc = locations.get(idx);
        for (String color : Arrays.asList("red", "blue", "green")) {
            // Check if the color conflicts with already colored neighbors
            boolean conflict = false;
            for (String neighbor : neighbors.get(loc)) {
                if (colors.containsKey(neighbor) && colors.get(neighbor).equals(color)) {
                    conflict = true;
                    break;
                }
            }

            if (!conflict) {
                colors.put(loc, color);
                if (backtrack(idx + 1, colors, locations, neighbors)) {
                    return true;
                }
                colors.remove(loc);
            }
        }

        return false;
    }
}
