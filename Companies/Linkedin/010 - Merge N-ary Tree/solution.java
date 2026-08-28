import java.util.*;

// Node class for n-ary tree
class Node {
    int val;
    List<Node> children;

    Node(int val) {
        this.val = val;
        this.children = new ArrayList<>();
    }
}

public class Solution {

    public Node mergeTrees(Node root1, Node root2) {
        // Base cases
        if (root1 == null && root2 == null)
            return null;
        if (root1 == null)
            return root2; 
        if (root2 == null)
            return root1; 

        root1.val += root2.val;

        int maxChildren = Math.max(root1.children.size(), root2.children.size());

        // Extend root1's children list if needed
        while (root1.children.size() < root2.children.size()) {
            root1.children.add(null);
        }

        // Merge children at corresponding positions
        for (int i = 0; i < maxChildren; i++) {
            Node child1 = i < root1.children.size() ? root1.children.get(i) : null;
            Node child2 = i < root2.children.size() ? root2.children.get(i) : null;

            if (child1 != null && child2 != null) {
                root1.children.set(i, mergeTrees(child1, child2));
            } else if (child1 == null && child2 != null) {
                root1.children.set(i, child2);
            }
            
        }

        return root1;
    }

    // Helper function for visualizing the result
    public List<List<Integer>> printLevelOrder(Node root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null)
            return result;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                Node node = queue.poll();
                level.add(node.val);

                for (Node child : node.children) {
                    if (child != null) {
                        queue.offer(child);
                    }
                }
            }
            result.add(level);
        }
        return result;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }

    private static void test1() {
        System.out.println("===== Test 1: Different number of children =====");

        Solution solution = new Solution();

        // root1: 
        //
        //    1
        //  / | \
        // 2  3  5

        // root2:
        //
        //   4
        //   |
        //   6
        Node root1 = new Node(1);
        root1.children.add(new Node(2));
        root1.children.add(new Node(3));
        root1.children.add(new Node(5));

        Node root2 = new Node(4);
        root2.children.add(new Node(6));

        Node merged = solution.mergeTrees(root1, root2);
        System.out.println(solution.printLevelOrder(merged)); // Expected: [[5], [8, 3, 5]]
    }

    private static void test2() {
        System.out.println("===== Test 2: Simple merge =====");

        Solution solution = new Solution();

        // root1: 
        // 
        //   1
        //  / \
        // 2   3
        
        // root2:
        //
        //   2
        //  / \
        // 1   4
        Node root1 = new Node(1);
        root1.children.add(new Node(2));
        root1.children.add(new Node(3));

        Node root2 = new Node(2);
        root2.children.add(new Node(1));
        root2.children.add(new Node(4));

        Node merged = solution.mergeTrees(root1, root2);
        System.out.println(solution.printLevelOrder(merged)); // Expected: [[3], [3, 7]]
    }

    private static void test3() {
        System.out.println("===== Test 3: Complex multi-level tree =====");

        Solution solution = new Solution();

        // root1:
        //
        //   1
        //  / \
        // 2   3
        // |   /\
        // 4  5  7
        
        // root2:
        //
        //    2
        //  / | \
        // 1  4  9
        // |  |
        // 3  6
        //    |
        //    8

        Node root1 = new Node(1);
        Node child1 = new Node(2);
        child1.children.add(new Node(4));
        root1.children.add(child1);

        Node child2 = new Node(3);
        Node grandchild = new Node(5);
        grandchild.children.add(new Node(7));
        child2.children.add(grandchild);
        root1.children.add(child2);

        Node root2 = new Node(2);
        Node child3 = new Node(1);
        child3.children.add(new Node(3));
        root2.children.add(child3);

        Node child4 = new Node(4);
        Node grandchild2 = new Node(6);
        grandchild2.children.add(new Node(8));
        child4.children.add(grandchild2);
        root2.children.add(child4);

        root2.children.add(new Node(9));

        Node merged = solution.mergeTrees(root1, root2);
        System.out.println(solution.printLevelOrder(merged)); // Expected: [[3], [3, 7, 9], [7, 11], [15]]
    }

    private static void test4() {
        System.out.println("===== Test 4: One null tree =====");

        Solution solution = new Solution();

        // root1: 
        // 
        //   1
        //  / \
        // 2   3
        Node root1 = new Node(1);
        root1.children.add(new Node(2));
        root1.children.add(new Node(3));

        Node root2 = null;

        Node merged = solution.mergeTrees(root1, root2);
        System.out.println(solution.printLevelOrder(merged)); // Expected: [[1], [2, 3]]
    }

    private static void test5() {
        System.out.println("===== Test 5: Both null trees =====");

        Solution solution = new Solution();

        Node root1 = null;
        Node root2 = null;

        Node merged = solution.mergeTrees(root1, root2);
        System.out.println(solution.printLevelOrder(merged)); // Expected: []
    }
}
