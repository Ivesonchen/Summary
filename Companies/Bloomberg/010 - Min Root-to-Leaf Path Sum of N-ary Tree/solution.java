import java.util.*;

class Node {
    int val;
    List<Node> children;
    
    public Node() {
        this.val = 0;
        this.children = new ArrayList<>();
    }
    
    public Node(int val) {
        this.val = val;
        this.children = new ArrayList<>();
    }
    
    public Node(int val, List<Node> children) {
        this.val = val;
        this.children = children != null ? children : new ArrayList<>();
    }
}

public class Solution {
    public int minPathSum(Node root) {
        if (root == null) {
            return 0;
        }

        if (root.children.isEmpty()) {
            return root.val;
        }

        // Find the minimum path sum among all children.
        int min_child_path = Integer.MAX_VALUE;
        for (Node child : root.children) {
            min_child_path = Math.min(min_child_path, minPathSum(child));
        }

        return root.val + min_child_path;
    }

    // Helper function to serialize an N-ary tree from a list (level-order serialization)
    public static Node buildTree(List<Integer> data) {
        if (data == null || data.isEmpty() || data.get(0) == null) {
            return null;
        }

        Node root = new Node(data.get(0));
        Queue<Node> queue = new ArrayDeque<>();
        queue.offer(root);
        
        int i = 2; 
        while (!queue.isEmpty() && i < data.size()) {
            Node parent = queue.poll();
            
            while (i < data.size() && data.get(i) != null) {
                Node child = new Node(data.get(i));
                parent.children.add(child);
                queue.offer(child);
                i++;
            }
            
            i++;
        }
                
        return root;
    }

    // Tree for Example 1:
    //              1
    //       /    /   \     \
    //      2    3     4      5
    //         / \    |     /  \
    //        6   7   8    9    10
    //            |   |    |
    //            11  12   13
    //            |
    //            14
    public static void test1() {
        System.out.println("========== Example 1 ==========");
        Solution sol = new Solution();
        List<Integer> data = Arrays.asList(1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14);
        Node root = buildTree(data);
        int result = sol.minPathSum(root);
        System.out.println("Result: " + result);  // Expected: 3
        System.out.println();
    }

    // Tree for Example 2:
    //   10
    //   |
    //   5
    //   |
    //   1
    //   |
    //  -1
    public static void test2() {
        System.out.println("========== Example 2 ==========");
        Solution sol = new Solution();
        List<Integer> data = Arrays.asList(10, null, 5, null, 1, null, -1);
        Node root = buildTree(data);
        int result = sol.minPathSum(root);
        System.out.println("Result: " + result);  // Expected: 15
        System.out.println();
    }

    // Tree for Example 3:
    //       1
    //    /  |  \
    //   10 20   5
    //      / \
    //     1   1
    public static void test3() {
        System.out.println("========== Example 3 ==========");
        Solution sol = new Solution();
        List<Integer> data = Arrays.asList(1, null, 10, 20, 5, null, null, 1, 1, null);
        Node root = buildTree(data);
        int result = sol.minPathSum(root);
        System.out.println("Input: " + data);
        System.out.println("Result: " + result);  // Expected: 6
        System.out.println();
    }

    // Tree for Example 4:
    //       1
    //      / \
    //    100  2
    //         |
    //         3
    //         |
    //         4
    public static void test4() {
        System.out.println("========== Example 4 ==========");
        Solution sol = new Solution();
        List<Integer> data = Arrays.asList(1, null, 100, 2, null, null, 3, null, 4);
        Node root = buildTree(data);
        int result = sol.minPathSum(root);
        System.out.println("Input: " + data);
        System.out.println("Result: " + result);  // Expected: 10
        System.out.println();
    }

    // Tree for Example 5:
    // (empty tree)
    public static void test5() {
        System.out.println("========== Example 5 ==========");
        Solution sol = new Solution();
        Node root = buildTree(new ArrayList<>());
        int result = sol.minPathSum(root);
        System.out.println("Result: " + result);  // Expected: 0
        System.out.println();
    }

    // Tree for Example 6:
    //   42
    public static void test6() {
        System.out.println("========== Example 6 ==========");
        Solution sol = new Solution();
        Node root = buildTree(Arrays.asList(42));
        int result = sol.minPathSum(root);
        System.out.println("Result: " + result);  // Expected: 42
        System.out.println();
    }

    // Tree for Example 7:
    //      -5
    //     /  \
    //   -10  -2
    //        |
    //        -1
    public static void test7() {
        System.out.println("========== Example 7 ==========");
        Solution sol = new Solution();
        List<Integer> data = Arrays.asList(-5, null, -10, -2, null, null, -1);
        Node root = buildTree(data);
        int result = sol.minPathSum(root);
        System.out.println("Result: " + result);  // Expected: -15
        System.out.println();
    }

    // Tree for Example 8:
    //          0
    //       /  |  \
    //     -1  -2  -3
    //     |    |
    //   -10   10
    //     |
    //    -5
    public static void test8() {
        System.out.println("========== Example 8 ==========");
        Solution sol = new Solution();
        List<Integer> data = Arrays.asList(0, null, -1, -2, -3, null, -10, null, 10, null, null, -5);
        Node root = buildTree(data);
        int result = sol.minPathSum(root);
        System.out.println("Result: " + result);  // Expected: -16
        System.out.println();
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
        test7();
        test8();
    }
}
