import java.util.*;
import java.math.*;

class Solution {
    public int drainagePartition(List<Integer> parent, List<Integer> input) {
        int n = parent.size();
        if (n <= 1) {
            return 0;
        }

        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            int p = parent.get(i);
            children.get(p).add(i);
        }

        int[] flow = new int[n];
        dfs(0, children, input, flow);
        
        int totalTree = flow[0];
        int bestDiff = totalTree;
        for (int v = 1; v < n; v++) {
            int subFlow = flow[v];
            int diff = subFlow - (totalTree - subFlow);
            if (diff < 0) {
                diff = -diff;
            }
            if (diff < bestDiff) {
                bestDiff = diff;
            }
        }
        return bestDiff;
    }

    private int dfs(int node, List<List<Integer>> children, List<Integer> inputFlow, int[] flow) {
        int total = inputFlow.get(node);
        for (int child : children.get(node)) {
            total += dfs(child, children, inputFlow, flow);
        }
        flow[node] = total;
        return total;
    }
}
