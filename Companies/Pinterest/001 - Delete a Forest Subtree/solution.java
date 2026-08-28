import java.util.*;

class Solution {
    public int[] deleteSubtree(int[] parentIndex, int target) {
        List<List<Integer>> children = buildChildren(parentIndex);
        int[] stack = new int[parentIndex.length];
        int top = 0;
        stack[top++] = target;

        while (top > 0) {
            int node = stack[--top];
            parentIndex[node] = -1;

            for (int child : children.get(node)) {
                stack[top++] = child;
            }
        }

        return parentIndex;
    }

    private List<List<Integer>> buildChildren(int[] parentIndex) {
        int nodeCount = parentIndex.length;
        List<List<Integer>> children = new ArrayList<>();

        for (int node = 0; node < nodeCount; node++) {
            children.add(new ArrayList<>());
        }

        for (int node = 0; node < nodeCount; node++) {
            int parent = parentIndex[node];
            if (parent != node) {
                children.get(parent).add(node);
            }
        }

        return children;
    }
}
