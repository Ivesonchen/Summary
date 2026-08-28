import java.util.*;

class TreeNode {
    public char ch;
    public int count;
    public TreeNode left;
    public TreeNode right;

    public TreeNode(char ch, int count) {
        this.ch = ch;
        this.count = count;
        this.left = null;
        this.right = null;
    }

    @Override
    public String toString() {
        return ch + ", " + count;
    }
}

public class Solution {
    public TreeNode buildTree(String s) {
        // Count frequencies
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        // Sort by frequency ascending, then lex ascending
        List<TreeNode> nodes = new ArrayList<>();
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            nodes.add(new TreeNode(entry.getKey(), entry.getValue()));
        }

        nodes.sort((a, b) -> {
            if (a.count != b.count)
                return a.count - b.count;
            return a.ch - b.ch;
        });

        // Build tree from right to left (most rare merged first)
        int n = nodes.size();
        if (n == 0)
            return null;
        if (n == 1)
            return nodes.get(0);

        TreeNode root = new TreeNode('#', nodes.get(0).count + nodes.get(1).count);
        root.left = nodes.get(0);
        root.right = nodes.get(1);

        for (int i = 2; i < n; i++) {
            TreeNode parent = new TreeNode('#', nodes.get(i).count + root.count);
            parent.left = nodes.get(i);
            parent.right = root;
            root = parent;
        }

        return root;
    }

    /*
    * Helper function to serialize the tree for easier visualization.
    */
    public static String printTreeAsArray(TreeNode root) {
        if (root == null) {
            return "[]";
        }

        List<String> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            result.add("\"" + node.toString() + "\"");

            if (node.left != null) {
                queue.offer(node.left);
            }
            if (node.right != null) {
                queue.offer(node.right);
            }
        }

        return "[" + String.join(", ", result) + "]";
    }

    public static void main(String[] args) {
        System.out.println("--- Test Case 1 ---");
        String s1 = "aabbbbbcDDD";
        TreeNode res1 = (new Solution()).buildTree(s1);
        System.out.println(printTreeAsArray(res1)); 
        // Expected output (level-order): ["#, 11", "b, 5", "#, 6", "D, 3", "#, 3", "c, 1", "a, 2"]

        System.out.println("\n--- Test Case 2 ---");
        String s2 = "AABBC";
        TreeNode res2 = (new Solution()).buildTree(s2);
        System.out.println(printTreeAsArray(res2));
        // Expected output (level-order): ["#, 5", "B, 2", "#, 3", "C, 1", "A, 2"]

        System.out.println("\n--- Test Case 3 ---");
        String s3 = "AAAaaaBBBbbb";
        TreeNode res3 = (new Solution()).buildTree(s3);
        System.out.println(printTreeAsArray(res3));
        // Expected output (level-order): ["#, 12", "b, 3", "#, 9", "a, 3", "#, 6", "A, 3", "B, 3"]

        System.out.println("\n--- Test Case 4 ---");
        String s4 = "zzzzzz";
        TreeNode res4 = (new Solution()).buildTree(s4);
        System.out.println(printTreeAsArray(res4));
        // Expected output (level-order): ["z, 6"]

        System.out.println("\n--- Test Case 5 ---");
        String s5 = "abcdef";
        TreeNode res5 = (new Solution()).buildTree(s5);
        System.out.println(printTreeAsArray(res5));
        // Expected output (level-order): ["#, 6", "f, 1", "#, 5", "e, 1", "#, 4", "d, 1", "#, 3", "c, 1", "#, 2", "a, 1", "b, 1"]

        System.out.println("\n--- Test Case 6 ---");
        String s6 = "q";
        TreeNode res6 = (new Solution()).buildTree(s6);
        System.out.println(printTreeAsArray(res6));
        // Expected output (level-order): ["q, 1"]
    }
}
