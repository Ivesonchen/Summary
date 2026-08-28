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
    public boolean doesPathExist(TreeNode root, List<Integer> path) {
        if (root == null || path == null || path.isEmpty()) {
            return false;
        }
        return dfs(root, path, 0);
    }

    private boolean dfs(TreeNode node, List<Integer> path, int index) {
        if (node == null || node.val != path.get(index)) {
            return false;
        }

        if(index == path.size() - 1){
            return true;
        }

        for (TreeNode child : node.children) {
            if (dfs(child, path, index + 1)) {
                return true;
            }
        }
        return false;
    }

    // Test cases
    public static void main(String[] args) {
        // Test case 1
        // Tree structure:
        //         1
        //       / | \
        //      2  3  2
        //     /     / \
        //    5     4   3
        TreeNode root1 = new TreeNode(1);
        TreeNode child1_1 = new TreeNode(2);
        TreeNode child1_2 = new TreeNode(3);
        TreeNode child1_3 = new TreeNode(2);
        TreeNode grandChild1_1 = new TreeNode(5);
        TreeNode grandChild1_2 = new TreeNode(4);
        TreeNode grandChild1_3 = new TreeNode(3);

        root1.children = List.of(child1_1, child1_2, child1_3);
        child1_1.children = List.of(grandChild1_1);
        child1_3.children = List.of(grandChild1_2, grandChild1_3);

        Solution solution1 = new Solution();
        System.out.println("==== Test case 1 ====");
        System.out.println(solution1.doesPathExist(root1, List.of(1, 2, 5))); // Expected output: true
        System.out.println(solution1.doesPathExist(root1, List.of(1, 2, 3))); // Expected output: true
        System.out.println(solution1.doesPathExist(root1, List.of(2, 3))); // Expected output: false
        System.out.println(solution1.doesPathExist(root1, List.of(2, 4))); // Expected output: false
        System.out.println(solution1.doesPathExist(root1, List.of(1, 2, 3, 4))); // Expected output: false

        // Test case 2
        // Tree structure:
        //          1
        //        /   \
        //      2       3
        //    / | \    / \
        //   3  4  4  4   5
        //   |
        //   6
        TreeNode root2 = new TreeNode(1);
        TreeNode child2_1 = new TreeNode(2);
        TreeNode child2_2 = new TreeNode(3);
        TreeNode grandChild2_1 = new TreeNode(3);
        TreeNode grandChild2_2 = new TreeNode(4);
        TreeNode grandChild2_3 = new TreeNode(4);
        TreeNode grandChild2_4 = new TreeNode(4);
        TreeNode grandChild2_5 = new TreeNode(5);
        TreeNode grandChild3_1 = new TreeNode(5);

        root2.children = List.of(child2_1, child2_2);
        child2_1.children = List.of(grandChild2_1, grandChild2_2, grandChild2_3);
        child2_2.children = List.of(grandChild2_4, grandChild2_5);
        grandChild2_1.children = List.of(grandChild3_1);

        Solution solution2 = new Solution();
        System.out.println("==== Test case 2 ====");
        System.out.println(solution2.doesPathExist(root2, List.of(3, 5))); // Expected output: false
        System.out.println(solution2.doesPathExist(root2, List.of(1, 3, 5))); // Expected output: true
        System.out.println(solution2.doesPathExist(root2, List.of(1, 2, 4))); // Expected output: true
        System.out.println(solution2.doesPathExist(root2, List.of(3, 4))); // Expected output: false
        System.out.println(solution2.doesPathExist(root2, List.of(1))); // Expected output: true
        System.out.println(solution2.doesPathExist(root2, List.of(1, 3, 2))); // Expected output: false
    }
}
