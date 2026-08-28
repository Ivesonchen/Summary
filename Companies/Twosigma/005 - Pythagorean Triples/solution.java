import java.util.*;
import java.math.*;

class Solution {
    public int countPythagoreanTriples(int n, int[] treeFrom, int[] treeTo, int x, int y, int z) {
        // Build adjacency list
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < treeFrom.length; i++) {
            int u = treeFrom[i];
            int v = treeTo[i];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] distX = getDistances(n, adj, x);
        int[] distY = getDistances(n, adj, y);
        int[] distZ = getDistances(n, adj, z);

        int specialCount = 0;
        for (int i = 0; i < n; i++) {
            int d1 = distX[i];
            int d2 = distY[i];
            int d3 = distZ[i];

            int[] distances = {d1, d2, d3};
            Arrays.sort(distances);
            int a = distances[0];
            int b = distances[1];
            int c = distances[2];

            if (a * a + b * b == c * c) {
                if (a > 0) {
                    specialCount++;
                }
            }
        }
        
        return specialCount;
    }
    
    // BFS to find distances from a source node to all other nodes
    private int[] getDistances(int n, List<List<Integer>> adj, int startNode) {
        int[] dists = new int[n];
        Arrays.fill(dists, -1);
        dists[startNode] = 0;
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(startNode);
        
        while (!queue.isEmpty()) {
            int u = queue.poll();
            int currentDist = dists[u];
            
            for (int v : adj.get(u)) {
                if (dists[v] == -1) {
                    dists[v] = currentDist + 1;
                    queue.offer(v);
                }
            }
        }
        return dists;
    }
}
