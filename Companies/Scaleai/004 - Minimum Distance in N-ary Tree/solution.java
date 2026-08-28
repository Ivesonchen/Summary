import java.util.*;

class TreeNode {
    int val;
    List<TreeNode> children;

    TreeNode(int val) {
        this.val = val;
        this.children = new ArrayList<>();
    }
}

public class Solution {
    public int shortestDistance(TreeNode root, int a, int b) {
        Map<Integer, TreeNode> parentMap = new HashMap<>();
        TreeNode[] nodes = new TreeNode[2];

        // DFS to find nodes and build parent map
        Deque<TreeNode> stack = new ArrayDeque<>();
        Map<TreeNode, TreeNode> parentTracker = new HashMap<>();
        stack.push(root);
        parentTracker.put(root, null);

        while (!stack.isEmpty()) {
            TreeNode current = stack.pop();
            TreeNode parent = parentTracker.get(current);

            if (parent != null) {
                parentMap.put(current.val, parent);
            }

            if (current.val == a) {
                nodes[0] = current;
            }
            if (current.val == b) {
                nodes[1] = current;
            }

            for (TreeNode child : current.children) {
                stack.push(child);
                parentTracker.put(child, current);
            }
        }

        TreeNode node1 = nodes[0];
        TreeNode node2 = nodes[1];

        if (node1 == null || node2 == null) {
            return -1;
        }

        if (a == b) {
            return 0;
        }

        // Build path from node1 to root
        List<Integer> path1 = new ArrayList<>();
        TreeNode current = node1;
        while (current != null) {
            path1.add(current.val);
            current = parentMap.get(current.val);
        }

        // Build path from node2 to root
        List<Integer> path2 = new ArrayList<>();
        current = node2;
        while (current != null) {
            path2.add(current.val);
            current = parentMap.get(current.val);
        }

        // Find LCA
        Set<Integer> path2Set = new HashSet<>(path2);
        Integer lca = null;
        for (Integer val : path1) {
            if (path2Set.contains(val)) {
                lca = val;
                break;
            }
        }

        if (lca == null) {
            return -1;
        }

        int dist1 = path1.indexOf(lca);
        int dist2 = path2.indexOf(lca);
        return dist1 + dist2;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
        test6();
    }

    private static void test1() {
        System.out.println("===== Test 1 =====");
        //       1
        //    /  | \  \
        //   2   3  4  5
        // / | \   / \
        // 6 7 8   9 10
        //     |
        //    11
        Solution solution = new Solution();
        TreeNode node1 = new TreeNode(1);
        TreeNode node2 = new TreeNode(2);
        TreeNode node3 = new TreeNode(3);
        TreeNode node4 = new TreeNode(4);
        TreeNode node5 = new TreeNode(5);
        TreeNode node6 = new TreeNode(6);
        TreeNode node7 = new TreeNode(7);
        TreeNode node8 = new TreeNode(8);
        TreeNode node9 = new TreeNode(9);
        TreeNode node10 = new TreeNode(10);
        TreeNode node11 = new TreeNode(11);

        node1.children.add(node2);
        node1.children.add(node3);
        node1.children.add(node4);
        node1.children.add(node5);
        node2.children.add(node6);
        node2.children.add(node7);
        node2.children.add(node8);
        node4.children.add(node9);
        node4.children.add(node10);
        node8.children.add(node11);

        System.out.println(solution.shortestDistance(node1, 11, 9)); // Expected: 5
    }

    private static void test2() {
        System.out.println("===== Test 2 =====");
        //      1
        //   / | | \
        //  2  3 4  5
        // /|\    / | \
        // 6 7 8 9 10 11
        Solution solution = new Solution();
        TreeNode node1 = new TreeNode(1);
        TreeNode node2 = new TreeNode(2);
        TreeNode node3 = new TreeNode(3);
        TreeNode node4 = new TreeNode(4);
        TreeNode node5 = new TreeNode(5);
        TreeNode node6 = new TreeNode(6);
        TreeNode node7 = new TreeNode(7);
        TreeNode node8 = new TreeNode(8);
        TreeNode node9 = new TreeNode(9);
        TreeNode node10 = new TreeNode(10);
        TreeNode node11 = new TreeNode(11);

        node1.children.add(node2);
        node1.children.add(node3);
        node1.children.add(node4);
        node1.children.add(node5);
        node2.children.add(node6);
        node2.children.add(node7);
        node2.children.add(node8);
        node5.children.add(node9);
        node5.children.add(node10);
        node5.children.add(node11);

        System.out.println(solution.shortestDistance(node1, 6, 10)); // Expected: 4
    }

    private static void test3() {
        System.out.println("===== Test 3 =====");
        //  1
        //  |
        //  2
        // / \
        // 3  4
        // | / \
        // 5 6 7
        Solution solution = new Solution();
        TreeNode node1 = new TreeNode(1);
        TreeNode node2 = new TreeNode(2);
        TreeNode node3 = new TreeNode(3);
        TreeNode node4 = new TreeNode(4);
        TreeNode node5 = new TreeNode(5);
        TreeNode node6 = new TreeNode(6);
        TreeNode node7 = new TreeNode(7);
        node1.children.add(node2);
        node2.children.add(node3);
        node2.children.add(node4);
        node3.children.add(node5);
        node4.children.add(node6);
        node4.children.add(node7);
        System.out.println(solution.shortestDistance(node1, 5, 7)); // Expected: 4
    }

    private static void test4() {
        System.out.println("===== Test 4 =====");
        // 1
        // |
        // 2
        Solution solution = new Solution();
        TreeNode node1 = new TreeNode(1);
        TreeNode node2 = new TreeNode(2);
        node1.children.add(node2);
        System.out.println(solution.shortestDistance(node1, 999, 999)); // Expected: -1
    }

    private static void test5() {
        System.out.println("===== Test 5 =====");
        // 100
        Solution solution = new Solution();
        TreeNode node100 = new TreeNode(100);
        System.out.println(solution.shortestDistance(node100, 100, 100)); // Expected: 0
    }

    private static void test6() {
        System.out.println("===== Test 6 =====");
        // 100
        // |
        // 200
        // |
        // 300
        // |
        // 400
        Solution solution = new Solution();
        TreeNode node100 = new TreeNode(100);
        TreeNode node200 = new TreeNode(200);
        TreeNode node300 = new TreeNode(300);
        TreeNode node400 = new TreeNode(400);
        node100.children.add(node200);
        node200.children.add(node300);
        node300.children.add(node400);
        System.out.println(solution.shortestDistance(node100, 100, 400)); // Expected: 3
    }
}
