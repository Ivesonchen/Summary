import java.util.*;

class TreeNode {
    int val;
    List<TreeNode> children;

    TreeNode(int val) {
        this.val = val;
        this.children = new ArrayList<>();
    }
}

class Solution {
    private int maxHeight;
    private Set<Integer> deletedSet;

    public int calculateHeight(TreeNode root, List<Integer> deletedIds) {
        maxHeight = 0;
        deletedSet = new HashSet<>(deletedIds);

        dfs(root, 0);

        return maxHeight;
    }

    private void dfs(TreeNode node, int keptDepth) {
        if (node == null) {
            return;
        }

        if (deletedSet.contains(node.val)) {
            for (TreeNode child : node.children) {
                dfs(child, keptDepth);
            }
            return;
        }

        int currentDepth = keptDepth + 1;
        maxHeight = Math.max(maxHeight, currentDepth);

        for (TreeNode child : node.children) {
            dfs(child, currentDepth);
        }
    }

    public static void main(String[] args) {
        System.out.println("===== Test 1 =====");
        // Tree structure:
        //    1
        //   /|\
        //  2 3 4
        // /|
        // 5 6
        TreeNode root1 = new TreeNode(1);
        TreeNode node2 = new TreeNode(2);
        TreeNode node3 = new TreeNode(3);
        TreeNode node4 = new TreeNode(4);
        TreeNode node5 = new TreeNode(5);
        TreeNode node6 = new TreeNode(6);
        root1.children = Arrays.asList(node2, node3, node4);
        node2.children = Arrays.asList(node5, node6);
        int res1 = (new Solution()).calculateHeight(root1, Arrays.asList(2));
        System.out.println(res1); // Expected: 2

        System.out.println("===== Test 2 =====");
        // Tree structure:
        // 1
        // |
        // 2
        // |
        // 3
        // |
        // 4
        TreeNode root2 = new TreeNode(1);
        TreeNode c2 = new TreeNode(2);
        TreeNode c3 = new TreeNode(3);
        TreeNode c4 = new TreeNode(4);
        root2.children = Arrays.asList(c2);
        c2.children = Arrays.asList(c3);
        c3.children = Arrays.asList(c4);
        int res2 = (new Solution()).calculateHeight(root2, new ArrayList<>());
        System.out.println(res2); // Expected: 4

        System.out.println("===== Test 3 =====");
        // Tree structure:
        // 1
        // |
        // 2
        // / \
        // 3 4
        TreeNode root3 = new TreeNode(1);
        TreeNode p2 = new TreeNode(2);
        TreeNode p3 = new TreeNode(3);
        TreeNode p4 = new TreeNode(4);
        root3.children = Arrays.asList(p2);
        p2.children = Arrays.asList(p3, p4);
        int res3 = (new Solution()).calculateHeight(root3, Arrays.asList(3));
        System.out.println(res3); // Expected: 3

        System.out.println("===== Test 4 =====");
        // Tree structure:
        // 1
        // |
        // 2
        // |
        // 3
        // |
        // 4
        // |
        // 5
        TreeNode chain1 = new TreeNode(1);
        TreeNode chain2 = new TreeNode(2);
        TreeNode chain3 = new TreeNode(3);
        TreeNode chain4 = new TreeNode(4);
        TreeNode chain5 = new TreeNode(5);
        chain1.children = Arrays.asList(chain2);
        chain2.children = Arrays.asList(chain3);
        chain3.children = Arrays.asList(chain4);
        chain4.children = Arrays.asList(chain5);
        int res4 = (new Solution()).calculateHeight(chain1, Arrays.asList(2, 4));
        System.out.println(res4); // Expected: 3

        System.out.println("===== Test 5 =====");
        // Tree structure:
        //      1
        //      |
        //      2
        //  / / /\ \ \ \ \
        // 3 4 5 6 7 8 9 10
        TreeNode wide1 = new TreeNode(1);
        TreeNode wide2 = new TreeNode(2);
        List<TreeNode> wideChildren = new ArrayList<>();
        for (int i = 3; i <= 10; i++) {
            wideChildren.add(new TreeNode(i));
        }
        wide1.children = Arrays.asList(wide2);
        wide2.children = wideChildren;
        int res5 = (new Solution()).calculateHeight(wide1, Arrays.asList(2));
        System.out.println(res5); // Expected: 2

        System.out.println("===== Test 6 =====");
        // Tree structure:
        //      1
        //    / | \
        //    2 3  4
        //  /| /\  | \
        // 5 6 7 8 9 10
        TreeNode branch1 = new TreeNode(1);
        TreeNode branch2 = new TreeNode(2);
        TreeNode branch3 = new TreeNode(3);
        TreeNode branch4 = new TreeNode(4);
        TreeNode branch5 = new TreeNode(5);
        TreeNode branch6 = new TreeNode(6);
        TreeNode branch7 = new TreeNode(7);
        TreeNode branch8 = new TreeNode(8);
        TreeNode branch9 = new TreeNode(9);
        TreeNode branch10 = new TreeNode(10);
        branch1.children = Arrays.asList(branch2, branch3, branch4);
        branch2.children = Arrays.asList(branch5, branch6);
        branch3.children = Arrays.asList(branch7, branch8);
        branch4.children = Arrays.asList(branch9, branch10);
        int res6 = (new Solution()).calculateHeight(branch1, Arrays.asList(3, 7));
        System.out.println(res6); // Expected: 3

        System.out.println("===== Test 7 =====");
        // Tree structure:
        // 1
        TreeNode single = new TreeNode(1);
        int res7 = (new Solution()).calculateHeight(single, new ArrayList<>());
        System.out.println(res7); // Expected: 1

        System.out.println("===== Test 8 =====");
        // Tree structure:
        //      1
        // / / / |\ \ \ \
        // 2 3 4 5 6 7 8 9
        TreeNode star1 = new TreeNode(1);
        TreeNode star2 = new TreeNode(2);
        TreeNode star3 = new TreeNode(3);
        TreeNode star4 = new TreeNode(4);
        TreeNode star5 = new TreeNode(5);
        star1.children = Arrays.asList(star2, star3, star4, star5);
        int res8 = (new Solution()).calculateHeight(star1, Arrays.asList(2, 3, 4, 5));
        System.out.println(res8); // Expected: 1
    }
}
