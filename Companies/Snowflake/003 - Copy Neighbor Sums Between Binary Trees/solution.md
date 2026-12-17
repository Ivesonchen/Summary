# Copy Neighbor Sums Between Binary Trees

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | BINARY_TREE |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/69c42bb321f6ab4226965a1b/practice?questionId=69c42c3e21f6ab4226965a1f |

## Problem

*(This question is a variation of the LeetCode question [617. Merge Two Binary Trees](https://leetcode.com/problems/merge-two-binary-trees/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given `trees` which stand for a list of binary trees. A node's **neighbor sum** is defined as the sum of the node's value and the values of its left and right children, treating absent children as 0.

Apply the neighbor sum contribution from every tree in `trees` except the last onto the last tree, in order from left to right:

- For each position that exists in a source tree, compute its neighbor sum and **add** it to the value of the corresponding node in the last tree.
- If the last tree has **no node** at that position, **create one** with the neighbor sum as its value.
- If a source tree has no node at a position where the last tree does, **leave** that node unchanged.

Return the root of the modified last (the rightmost) tree. The trees in `trees` are **not** required to have the same structure. A source tree that is `null` is skipped. If the last tree is `null`, it will be built entirely from the source contributions.

**Constraints:**
- 2 ≤ `trees.size()` ≤ `$$10^2$$`
- 0 ≤ number of nodes per tree ≤ `$$10^4$$`
- `$$-10^3$$` ≤ `node.val` ≤ `$$10^3$$`

**Example:**

> **Input:**
>```
> Tree 0:      Tree 1:      Tree 2 (dest):
>     2            3            10
>    / \          / \          /  \
>   1   4        2   5        20  30
>```
> trees.size() = 3
> **Output:** root = 27, left = 23, right = 39
> **Explanation:**
> Tree 2 is the destination. Trees 0 and 1 contribute their neighbor sums from left to right.
> - **Dest root** (initial 10): Tree 0 contributes 2 + 1 + 4 = 7, Tree 1 contributes 3 + 2 + 5 = 10 → 10 + 7 + 10 = **27**
> - **Dest left** (initial 20): Tree 0 contributes 1, Tree 1 contributes 2 → 20 + 1 + 2 = **23**
> - **Dest right** (initial 30): Tree 0 contributes 4, Tree 1 contributes 5 → 30 + 4 + 5 = **39**

## 推荐算法

**把源节点与目标位置配对遍历，缺哪一处就补哪一处**

节点的位置由从根出发的左右路径决定，与值无关。每次只从源树读当前值和两个直接孩子的值，不能把已经累加到目标树的数再算进去。按题干与方法签名返回修改后的根，测试表中的 null 不表示丢弃生成的树。

设有 k 棵树，前 k−1 棵共 n 个节点，最大高度 h，新建 b 个目标节点。按树列表随机访问计，时间 O(k + n)，遍历栈空间 O(h)，新增树空间 O(b)。

## 伪代码

```text
把最后一棵树作为目标，从左到右处理其余非空源树
    将源根与目标根配对压栈，根没有目标父节点
    每次取出一个源节点、对应的目标位置及其父节点和方向
        贡献值 = 源节点值 + 源左孩子值 + 源右孩子值，缺少的孩子算 0
        目标节点存在就加上贡献值，不存在就建节点并接到父节点的对应一侧，根缺失则更新目标根
        对存在的源孩子，将它与目标同侧的孩子位置配对压栈，记录当前目标节点为父
        源树没有孩子的一侧不改动目标
返回最终目标根
```

## Solution

```java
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
```

## Test cases

**Case 1**

```
Input:    arg0 = [{"val":2,"left":{"val":1,"left":null,"right":null},"right":{"val":4,"left":null,"right":null}}, {"val":3,"left":{"val":2,"left":null,"right":null},"right":{"val":5,"left":null,"right":null}}, {"val":10,"left":{"val":20,"left":null,"right":null},"right":{"val":30,"left":null,"right":null}}]
Expected: null
```

**Case 2**

```
Input:    arg0 = [{"val":4,"left":null,"right":null}, {"val":99,"left":null,"right":null}]
Expected: null
```

**Case 3**

```
Input:    arg0 = [{"val":5,"left":{"val":3,"left":null,"right":null},"right":{"val":8,"left":null,"right":null}}, {"val":1,"left":{"val":2,"left":null,"right":null},"right":{"val":4,"left":null,"right":null}}, {"val":7,"left":{"val":7,"left":null,"right":null},"right":{"val":7,"left":null,"right":null}}]
Expected: null
```

**Case 4**

```
Input:    arg0 = [{"val":10,"left":{"val":8,"left":{"val":6,"left":null,"right":null},"right":null},"right":null}, {"val":1,"left":{"val":2,"left":{"val":3,"left":null,"right":null},"right":null},"right":null}, {"val":9,"left":{"val":9,"left":{"val":9,"left":null,"right":null},"right":null},"right":null}]
Expected: null
```

**Case 5**

```
Input:    arg0 = [{"val":-5,"left":{"val":-10,"left":null,"right":null},"right":{"val":3,"left":null,"right":null}}, {"val":6,"left":{"val":-1,"left":null,"right":null},"right":{"val":-2,"left":null,"right":null}}, {"val":100,"left":{"val":100,"left":null,"right":null},"right":{"val":100,"left":null,"right":null}}]
Expected: null
```
