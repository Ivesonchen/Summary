import java.util.*;
import java.math.*;

public class Solution {
    public int countPairs(int n, int[][] connections) {
        // Union-Find to group people into connected components
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Union all connections
        for (int[] conn : connections) {
            union(parent, conn[0], conn[1]);
        }

        // Count size of each component
        Map<Integer, Integer> sizeMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            int count = sizeMap.getOrDefault(root, 0);
            sizeMap.put(root, count + 1);
        }

        // Calculate total possible pairs
        int totalPairs = n * (n - 1) / 2;

        // Calculate connected pairs within each component
        int connectedPairs = 0;
        for (int size : sizeMap.values()) {
            connectedPairs += size * (size - 1) / 2;
        }

        return totalPairs - connectedPairs;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int x, int y) {
        int rootX = find(parent, x);
        int rootY = find(parent, y);
        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
}
