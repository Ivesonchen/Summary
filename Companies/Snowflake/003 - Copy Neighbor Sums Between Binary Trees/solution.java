import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    private static class Frame {
        final TreeNode source;
        final TreeNode dest;
        final TreeNode parentDest;
        final boolean isLeft;

        Frame(TreeNode source, TreeNode dest, TreeNode parentDest, boolean isLeft) {
            this.source = source;
            this.dest = dest;
            this.parentDest = parentDest;
            this.isLeft = isLeft;
        }
    }

    public TreeNode convertSumTreeMultiple(List<TreeNode> trees) {
        TreeNode destRoot = trees.get(trees.size() - 1);

        for (int i = 0; i < trees.size() - 1; i++) {
            TreeNode sourceRoot = trees.get(i);
            if (sourceRoot == null) {
                continue;
            }

            Deque<Frame> stack = new ArrayDeque<>();
            stack.push(new Frame(sourceRoot, destRoot, null, false));

            while (!stack.isEmpty()) {
                Frame frame = stack.pop();
                TreeNode source = frame.source;
                TreeNode dest = frame.dest;
                TreeNode parentDest = frame.parentDest;

                int leftVal = source.left != null ? source.left.val : 0;
                int rightVal = source.right != null ? source.right.val : 0;
                int neighborSum = source.val + leftVal + rightVal;

                if (dest == null) {
                    dest = new TreeNode(neighborSum);
                    if (parentDest == null) {
                        destRoot = dest;
                    } else if (frame.isLeft) {
                        parentDest.left = dest;
                    } else {
                        parentDest.right = dest;
                    }
                } else {
                    dest.val = dest.val + neighborSum;
                }

                // push right before left so left is processed first (LIFO)
                if (source.right != null) {
                    stack.push(new Frame(source.right, dest.right, dest, false));
                }
                if (source.left != null) {
                    stack.push(new Frame(source.left, dest.left, dest, true));
                }
            }
        }

        return destRoot;
    }

    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
    }

    private static void test1() {
        System.out.println("===== Test Case 1 =====");
        // Tree 0:      Tree 1:      Tree 2 (dest):
        //     2            3            10
        //    / \          / \          /  \
        //   1   4        2   5        20  30
        TreeNode t0 = new TreeNode(2, new TreeNode(1), new TreeNode(4));
        TreeNode t1 = new TreeNode(3, new TreeNode(2), new TreeNode(5));
        TreeNode t2 = new TreeNode(10, new TreeNode(20), new TreeNode(30));

        List<TreeNode> trees = new ArrayList<>(Arrays.asList(t0, t1, t2));
        TreeNode result = (new Solution()).convertSumTreeMultiple(trees);        
        System.out.println("Root: " + result.val);        // Expected: 27
        System.out.println("Left: " + result.left.val);   // Expected: 23
        System.out.println("Right: " + result.right.val); // Expected: 39
    }

    private static void test2() {
        System.out.println("\n===== Test Case 2 =====");
        // Tree 0 (source):   Tree 1 (dest):
        //      5                  10
        //     / \
        //    3   8
        TreeNode t0 = new TreeNode(5, new TreeNode(3), new TreeNode(8));
        TreeNode t1 = new TreeNode(10);

        List<TreeNode> trees = new ArrayList<>(Arrays.asList(t0, t1));
        TreeNode result = (new Solution()).convertSumTreeMultiple(trees);
        System.out.println("Root: " + result.val);        // Expected: 26
        System.out.println("Left: " + result.left.val);   // Expected: 3
        System.out.println("Right: " + result.right.val); // Expected: 8
    }

    private static void test3() {
        System.out.println("\n===== Test Case 3 =====");
        // Tree 0 (source):   Tree 1 (dest):
        //      5                  10
        //                        /  \
        //                       3    7
        TreeNode t0 = new TreeNode(5);
        TreeNode t1 = new TreeNode(10, new TreeNode(3), new TreeNode(7));

        List<TreeNode> trees = new ArrayList<>(Arrays.asList(t0, t1));
        TreeNode result = (new Solution()).convertSumTreeMultiple(trees);
        System.out.println("Root: " + result.val);        // Expected: 15
        System.out.println("Left: " + result.left.val);   // Expected: 3
        System.out.println("Right: " + result.right.val); // Expected: 7
    }

    private static void test4() {
        System.out.println("\n===== Test Case 4 =====");
        // Tree 0:        Tree 1:      Tree 2 (dest):
        //    10              1            5
        //   /                \          /
        //  8                  2        4
        // /
        // 6
        TreeNode t0 = new TreeNode(10);
        t0.left = new TreeNode(8);
        t0.left.left = new TreeNode(6);

        TreeNode t1 = new TreeNode(1);
        t1.right = new TreeNode(2);

        TreeNode t2 = new TreeNode(5);
        t2.left = new TreeNode(4);

        List<TreeNode> trees = new ArrayList<>(Arrays.asList(t0, t1, t2));
        TreeNode result = (new Solution()).convertSumTreeMultiple(trees);
        System.out.println("Root: " + result.val);                   // Expected: 26
        System.out.println("Left: " + result.left.val);              // Expected: 18
        System.out.println("Left.Left: " + result.left.left.val);    // Expected: 6
        System.out.println("Right: " + result.right.val);            // Expected: 2
    }
}
