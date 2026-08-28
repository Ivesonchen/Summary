import java.util.*;

class Solution {

    private int[] parent;
    private int[] rank;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) {
            return;
        }
        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA] = rank[rootA] + 1;
        }
    }

    public int minTriggers(List<List<Integer>> balls, int d) {
        int n = balls.size();
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Group balls by shared column (same x), key -> list of [y, index]
        Map<Integer, List<int[]>> columns = new HashMap<>();
        // Group balls by shared row (same y), key -> list of [x, index]
        Map<Integer, List<int[]>> rows = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int x = balls.get(i).get(0);
            int y = balls.get(i).get(1);
            columns.putIfAbsent(x, new ArrayList<>());
            columns.get(x).add(new int[] {y, i});
            rows.putIfAbsent(y, new ArrayList<>());
            rows.get(y).add(new int[] {x, i});
        }

        // Within each column, sort by y and union adjacent balls within distance d
        for (List<int[]> group : columns.values()) {
            group.sort((a, b) -> a[0] - b[0]);
            for (int i = 1; i < group.size(); i++) {
                long gap = (long) group.get(i)[0] - group.get(i - 1)[0];
                if (gap <= d) {
                    union(group.get(i - 1)[1], group.get(i)[1]);
                }
            }
        }

        // Within each row, sort by x and union adjacent balls within distance d
        for (List<int[]> group : rows.values()) {
            group.sort((a, b) -> a[0] - b[0]);
            for (int i = 1; i < group.size(); i++) {
                long gap = (long) group.get(i)[0] - group.get(i - 1)[0];
                if (gap <= d) {
                    union(group.get(i - 1)[1], group.get(i)[1]);
                }
            }
        }

        // Count distinct roots = number of connected components
        int components = 0;
        for (int i = 0; i < n; i++) {
            if (find(i) == i) {
                components = components + 1;
            }
        }

        return components;
    }

}
