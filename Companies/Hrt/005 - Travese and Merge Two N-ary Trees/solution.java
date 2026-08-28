import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> preorderTraversal(List<List<Integer>> nodes) {
        if (nodes.isEmpty()) {
            return new ArrayList<>();
        }

        int size = nodes.size();
        boolean[] hasParent = new boolean[size];

        for (List<Integer> row : nodes) {
            for (int i = 2; i < row.size(); i++) {
                int childIdx = row.get(i);
                hasParent[childIdx] = true;
            }
        }

        int rootIdx = 0;
        while (rootIdx < size && hasParent[rootIdx]) {
            rootIdx++;
        }

        List<List<Integer>> result = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        stack.push(rootIdx);

        while (!stack.isEmpty()) {
            int nodeIdx = stack.pop();
            List<Integer> row = nodes.get(nodeIdx);
            result.add(Arrays.asList(row.get(0), row.get(1)));

            // Push children in reverse so preorder stays left-to-right.
            for (int pos = row.size() - 1; pos >= 2; pos--) {
                stack.push(row.get(pos));
            }
        }

        return result;
    }
}
