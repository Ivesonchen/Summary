import java.util.*;

// Definition for N-ary tree node
class Node {
    int val;
    List<Node> children;

    Node(int val) {
        this.val = val;
        this.children = new ArrayList<>();
    }
}

public class Solution {
    public List<List<Integer>> removeLeafNodes(Node root) {
        List<List<Integer>> days = new ArrayList<>();
        if (root == null)
            return days;

        dfs(root, days);
        return days;
    }

    private int dfs(Node node, List<List<Integer>> days) {
        int maxChildDay = 0;
        for (Node child : node.children) {
            maxChildDay = Math.max(maxChildDay, dfs(child, days) + 1);
        }

        if (days.size() == maxChildDay) {
            days.add(new ArrayList<>());
        }
        days.get(maxChildDay).add(node.val);
        return maxChildDay;
    }

    public static void main(String[] args) {
        // Test Case 1:
        //
        //   1
        // / | \
        // 2 3 4
        // |
        // 5
        //
        Node root1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);

        root1.children.add(node2);
        root1.children.add(node3);
        root1.children.add(node4);
        node2.children.add(node5);

        List<List<Integer>> res1 = (new Solution()).removeLeafNodes(root1);
        System.out.println(res1); // Expected: [[5, 3, 4], [2], [1]]

        // Test Case 2:
        // 1
        // |
        // 2
        // |
        // 3
        // |
        // 4
        //
        Node root2 = new Node(1);
        Node node2_2 = new Node(2);
        Node node3_2 = new Node(3);
        Node node4_2 = new Node(4);

        root2.children.add(node2_2);
        node2_2.children.add(node3_2);
        node3_2.children.add(node4_2);

        List<List<Integer>> res2 = (new Solution()).removeLeafNodes(root2);
        System.out.println(res2); // Expected: [[4], [3], [2], [1]]

        // Test Case 3:
        //
        //       1
        //     / | \ 
        //    2  3  4 
        //  / |     |\ 
        // 5  6    7  8 
        //   /|\    \
        // 9 10 11  12
        //
        Node root3 = new Node(1);
        Node n2 = new Node(2), n3 = new Node(3), n4 = new Node(4);
        Node n5 = new Node(5), n6 = new Node(6), n7 = new Node(7), n8 = new Node(8);
        Node n9 = new Node(9), n10 = new Node(10), n11 = new Node(11), n12 = new Node(12);

        root3.children.addAll(Arrays.asList(n2, n3, n4));
        n2.children.addAll(Arrays.asList(n5, n6));
        n4.children.addAll(Arrays.asList(n7, n8));
        n6.children.addAll(Arrays.asList(n9, n10, n11));
        n7.children.add(n12);

        List<List<Integer>> res3 = (new Solution()).removeLeafNodes(root3);
        System.out.println(res3); // Expected: [[5, 9, 10, 11, 3, 12, 8], [6, 7], [2, 4], [1]]

        // Test Case 4:
        Node root4 = new Node(42);
        List<List<Integer>> res4 = (new Solution()).removeLeafNodes(root4);
        System.out.println(res4); // Expected: [[42]]

        // Test Case 5:
        //
        //      1 
        //  /  |  \  \ 
        // 2   3  4   5
        //
        Node root5 = new Node(1);
        Node c2 = new Node(2), c3 = new Node(3), c4 = new Node(4), c5 = new Node(5);
        root5.children.addAll(Arrays.asList(c2, c3, c4, c5));

        List<List<Integer>> res5 = (new Solution()).removeLeafNodes(root5);
        System.out.println(res5); // Expected: [[2, 3, 4, 5], [1]]

    }
}
