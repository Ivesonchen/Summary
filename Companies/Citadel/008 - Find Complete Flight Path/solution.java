import java.util.*;
import java.math.*;

class Solution {
    private Map<String, PriorityQueue<String>> graph;
    private List<String> itinerary;
    
    private void dfs(String airport) {
        PriorityQueue<String> heap = graph.get(airport);
        while (heap != null && !heap.isEmpty()) {
            String nxt = heap.poll();
            dfs(nxt);
        }
        itinerary.add(airport);
    }
    
    public List<String> findItinerary(List<List<String>> tickets) {
        // Reset per call to avoid state leaking across runs
        graph = new HashMap<>();
        itinerary = new ArrayList<>();
        
        Map<String, Integer> indeg = new HashMap<>();
        Map<String, Integer> outdeg = new HashMap<>();
        Set<String> nodes = new HashSet<>();
        
        // Build graph + degree counts
        for (List<String> ticket : tickets) {
            String src = ticket.get(0);
            String dst = ticket.get(1);
            
            graph.computeIfAbsent(src, k -> new PriorityQueue<>()).add(dst);
            outdeg.put(src, outdeg.getOrDefault(src, 0) + 1);
            indeg.put(dst, indeg.getOrDefault(dst, 0) + 1);
            nodes.add(src);
            nodes.add(dst);
        }
        
        // Deduce start node
        String start = null;
        for (String node : nodes) {
            if (outdeg.getOrDefault(node, 0) - indeg.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }
        
        if (start == null) {
            start = Collections.min(nodes);
        }
        
        dfs(start);
        Collections.reverse(itinerary);
        return itinerary;
    }
}
