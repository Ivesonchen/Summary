import java.util.*;

class TreeNode {
    String value;
    List<TreeNode> children;

    public TreeNode(String value) {
        this.value = value;
        this.children = new ArrayList<>();
    }

    public void addChild(TreeNode child) {
        this.children.add(child);
    }
}
public class Solution {
    public TreeNode compressTree(TreeNode root, List<String> compressedNodes) {
        if (root == null) return null;
        Set<String> set = new HashSet<>(compressedNodes);
        compress(root, set);
        return root;
    }

    private void compress(TreeNode node, Set<String> set) {
        if (node == null) return;

        List<TreeNode> newChildren = new ArrayList<>();
        for (TreeNode child : node.children) {
            compress(child, set);
            if (set.contains(child.value)) {
                // Promote child's children to current node
                newChildren.addAll(child.children);
            } else {
                newChildren.add(child);
            }
        }
        node.children = newChildren;
    }

    // Helper function to convert the tree to list (level order traversal)
    // N-ary tree input serialization is represented in their level order traversal, each group of children is separated by the null value.
    public static List<String> serializeTree(TreeNode node) {
        List<String> result = new ArrayList<>();
        if (node == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(node);

        while (!queue.isEmpty()) {
            int size = queue.size();
            for(int i=0; i<size; i++) {
                TreeNode current = queue.poll();
                result.add(current.value);
                for (TreeNode child : current.children) {
                    queue.offer(child);
                }
            }
            result.add("null");
        }

        result.remove(result.size() - 1);
        return result;
    }

    // Test cases
    public static void main(String[] args) {
        // Test Case 1
        /*
        Tree before compression:
           A
         /   \
        B     C
        |\    |
        D E   F

        Compressed nodes: [B, F]

        Expected compressed tree:
           A
         / | \
        D  E  C
        */
        System.out.println("Test Case 1:");
        TreeNode A = new TreeNode("A");
        TreeNode B = new TreeNode("B");
        TreeNode C = new TreeNode("C");
        TreeNode D = new TreeNode("D");
        TreeNode E = new TreeNode("E");
        TreeNode F = new TreeNode("F");
        A.addChild(B);
        A.addChild(C);
        B.addChild(D);
        B.addChild(E);
        C.addChild(F);

        Solution solution1 = new Solution();
        solution1.compressTree(A, Arrays.asList("B", "F"));
        System.out.println(serializeTree(A)); // Expected output: [A, null, D, E, C]

        // Test Case 2
        /*
        Tree before compression:
           A
        /  |  \
        B  C  D
        |  |
        E  F
        |\
        G H

        Compressed nodes: [B, C, E]

        Expected compressed tree:
           A
        / | | \
        G H  F  D
        */
        System.out.println("Test Case 2:");
        TreeNode A2 = new TreeNode("A");
        TreeNode B2 = new TreeNode("B");
        TreeNode C2 = new TreeNode("C");
        TreeNode D2 = new TreeNode("D");
        TreeNode E2 = new TreeNode("E");
        TreeNode F2 = new TreeNode("F");
        TreeNode G2 = new TreeNode("G");
        TreeNode H2 = new TreeNode("H");
        A2.addChild(B2);
        A2.addChild(C2);
        A2.addChild(D2);
        B2.addChild(E2);
        C2.addChild(F2);
        E2.addChild(G2);
        E2.addChild(H2);

        Solution solution2 = new Solution();
        solution2.compressTree(A2, Arrays.asList("B", "C", "E"));
        System.out.println(serializeTree(A2)); // Expected output: [A, null, G, H, F, D]

        // Test Case 3
        /*
        Tree before compression:
             M
          /    \
        N        O
        |      / | \
        P     Q  R  S
        |
        T

        Compressed nodes: [N, O, Q]

        Expected compressed tree:
            M
         /  |  \
        P   R   S
        |
        T
        */
        System.out.println("Test Case 3:");
        TreeNode M = new TreeNode("M");
        TreeNode N = new TreeNode("N");
        TreeNode O = new TreeNode("O");
        TreeNode P = new TreeNode("P");
        TreeNode Q = new TreeNode("Q");
        TreeNode R = new TreeNode("R");
        TreeNode S = new TreeNode("S");
        TreeNode T = new TreeNode("T");
        M.addChild(N);
        M.addChild(O);
        N.addChild(P);
        P.addChild(T);
        O.addChild(Q);
        O.addChild(R);
        O.addChild(S);

        Solution solution3 = new Solution();
        solution3.compressTree(M, Arrays.asList("N", "O", "Q"));
        System.out.println(serializeTree(M)); // Expected output: [M, null, P, R, S, null, T]
    }
}
