import java.util.*;
import java.math.*;

class Solution {
    public int largestGroup(int n, int[][] connections) {
        if (n == 0) {
            return 0;
        }

        ArrayList<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] connection : connections) {
            int u = connection[0];
            int v = connection[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        ArrayList<Integer> order = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        parent[0] = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            order.add(node);

            for (int nei : graph.get(node)) {
                if (parent[nei] != -1) {
                    continue;
                }
                parent[nei] = node;
                stack.push(nei);
            }
        }

        int[] take = new int[n];
        int[] skip = new int[n];

        // Process children before parent.
        for (int i = order.size() - 1; i >= 0; i--) {
            int node = order.get(i);
            take[node] = 1;
            skip[node] = 0;

            for (int nei : graph.get(node)) {
                if (nei == parent[node]) {
                    continue;
                }
                take[node] += skip[nei];
                skip[node] += Math.max(take[nei], skip[nei]);
            }
        }

        return Math.max(take[0], skip[0]);
    }
}
