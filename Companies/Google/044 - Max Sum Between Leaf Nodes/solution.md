# Max Sum Between Leaf Nodes

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | EASY |
| Topics | BINARY_TREE, DEPTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/6769d41711bbd512d60ce760/practice?questionId=6769dd5b11bbd512d60ce762 |

## Problem

Given a binary tree in which each node holds an integer value, determine the maximum path sum that connects two leaf nodes. A leaf node is defined as a node that does not have any left or right children. The path, which must begin and end at leaf nodes, can pass through intermediate (parent) nodes. The path sum is calculated as the sum of the node values along the traversal.

**Constraints:**
- The number of nodes in tree is in the range `$$[1, 10^5]$$`.
- `$$-10^9 \leq \text{Node.val} \leq 10^9$$`
- A tree must be a binary tree.

**Example 1:**

> **Input:** [10, 2, 10, 20, 1, null, -25, null, null, null, null, 3, 4]
>
> ![image](https://res.cloudinary.com/algro/image/upload/v1735698590/preprod/post/6769d41711bbd512d60ce760/v07qgn4flx2aebjua2i1.jpg)
>
> **Output:** 23
> **Explanation:** The path with the highest sum is 20 → 2 → 1, yielding a total of 23.

**Example 2**:

> **Input:** [5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1]
>
> ![image](https://res.cloudinary.com/algro/image/upload/v1735782615/preprod/post/6769d41711bbd512d60ce760/c7kbgglxzmzkcvw1p7na.jpg)
>
> **Output:** 48
> **Explanation:** In this scenario, the path 7 → 11→ 4 → 5 → 8 → 13 produces the maximum sum of 48.

**Example 3**:

> **Input:** [1, -2, 3, 4, 5, -6, 2]
>
> ![image](https://res.cloudinary.com/algro/image/upload/v1735782749/preprod/post/6769d41711bbd512d60ce760/omeggymtbzqxt1or0gwk.jpg)
>
> **Output:** 9
> **Explanation:** The path 5 → -2→ 1→ 3 → 2 produces the maximum sum of 9.

## 推荐算法

**迭代后序遍历，分别计算向下单支和两叶之间的路径和**

两片不同叶子只在最近公共祖先处分到左右两支。向父节点只能交回一支，更新两叶答案时却必须同时有两支，不能用零代替负数路径。题目未规定不足两叶的结果，这里沿用 Integer.MIN_VALUE。路径和可超出 int，完整结果由 findMaxLeafToLeafSumLong 返回。

树有 n 个节点。每个节点进出两个栈各一次，按节点查表的平均时间合计 O(n)，栈和路径和表占 O(n) 空间。

## 伪代码

```text
用栈从根遍历，把访问顺序压入第二个栈，使弹出时孩子先于父节点
将两叶间的最佳和初始化为负无穷，所有路径和用 long 保存
依次弹出节点，计算从该节点走到某片叶子的最佳和
    叶子只取自身的值，只有一个孩子就必须加上那个孩子的向下和
    两个孩子都存在时，用左支和加节点值再加右支和更新两叶答案
        向上只传节点值加两支中较大的一支
没有两叶路径就返回 Integer.MIN_VALUE，否则返回最佳和
原 int 接口做精确转换，结果越界时抛出 ArithmeticException，不截断数值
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

public class Solution {
    private record Sums(long down, long betweenLeaves) {}

    private Sums compute(TreeNode root) {
        if (root == null) return new Sums(0, Integer.MIN_VALUE);
        Deque<TreeNode> pending = new ArrayDeque<>();
        Deque<TreeNode> order = new ArrayDeque<>();
        pending.push(root);
        while (!pending.isEmpty()) {
            TreeNode node = pending.pop();
            order.push(node);
            if (node.left != null) pending.push(node.left);
            if (node.right != null) pending.push(node.right);
        }

        Map<TreeNode, Long> down = new IdentityHashMap<>();
        long best = Long.MIN_VALUE;
        while (!order.isEmpty()) {
            TreeNode node = order.pop();
            if (node.left == null && node.right == null) {
                down.put(node, (long) node.val);
            } else if (node.left == null || node.right == null) {
                TreeNode child = node.left != null ? node.left : node.right;
                down.put(node, node.val + down.get(child));
            } else {
                long left = down.get(node.left), right = down.get(node.right);
                best = Math.max(best, left + node.val + right);
                down.put(node, node.val + Math.max(left, right));
            }
        }
        return new Sums(down.get(root), best == Long.MIN_VALUE ? Integer.MIN_VALUE : best);
    }

    public int maxLeafToLeafSum(TreeNode node) {
        return Math.toIntExact(compute(node).down());
    }

    public long findMaxLeafToLeafSumLong(TreeNode root) {
        return compute(root).betweenLeaves();
    }

    public int findMaxLeafToLeafSum(TreeNode root) {
        return Math.toIntExact(findMaxLeafToLeafSumLong(root));
    }
}
```

## Signature

```java
public int findMaxLeafToLeafSum(TreeNode root)
```

## Test cases

**Case 1**

```
Input:    root = [10, 2, 10, 20, 1, null, -25, null, null, null, null, 3, 4]
Expected: 23
```

**Case 2**

```
Input:    root = [5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1]
Expected: 48
```

**Case 3**

```
Input:    root = [1, -2, 3, 4, 5, -6, 2]
Expected: 9
```
