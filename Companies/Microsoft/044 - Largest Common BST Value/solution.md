# Largest Common BST Value

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH_TREE |
| Interview stage | ONSITE, SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67708803366afdc1233e4ffa/practice?questionId=67709b6d366afdc1233e4ffc |

## Problem

Given the roots of two Binary Search Trees (BSTs) containing integer values, find the greatest common integer present in both trees. If there is no common integer, return -1.

**Constraints:**
- The number of nodes in both trees is in the range `$$[1, 10^5]$$`.
- `$$-10^9 \leq \text{Node.val} \leq 10^9$$`
- Both trees are valid BSTs.

**Example 1:**
> **Input:** root1 = [5, 3, 7], root2 = [9, 5, 12, null, 7]
**Output:** 7
**Explanation:**  The common integers are 5 and 7. The greatest common integer is 7.
>- **Tree 1:**
>
> ![image](https://res.cloudinary.com/algro/image/upload/v1735428360/preprod/post/67708803366afdc1233e4ffa/uysm0xt77hhvk92oezzr.jpg)
> - **Tree 2:**
>
> ![image](https://res.cloudinary.com/algro/image/upload/v1735428504/preprod/post/67708803366afdc1233e4ffa/ykdtndrdnkxj16y1s5nu.jpg)

**Example 2:**
> **Input:** root1 = [10, 5, 15, 3, 7, 12, 18], root2 = [20, 15, 25, 10, 18]
**Output:** 18

**Example 3:**
> **Input:** root1 = [9, 5, 12, 3, 7, 10], root2 = [7, 3, 10, null, 5, null, 13]
**Output:** 10

## 推荐算法

**双栈逆中序遍历，归并两条降序序列**

二叉搜索树按右子树、根、左子树的顺序访问，值从大到小排列。两个栈顶不同，较大的那个不可能出现在另一棵树剩下的部分。只推进较大的一侧，第一次相等就是最大公共值。

两树的节点数为 n、m，高度为 h₁、h₂。每个节点至多进栈和出栈各一次，最坏时间 O(n + m)，空间 O(h₁ + h₂)。

## 伪代码

```text
为两棵树各准备一个栈，从根开始沿右孩子一路压栈
当两个栈都不为空时，比较两个栈顶的值
    若相等，返回这个公共值
    否则弹出值较大的那个节点
    从它的左孩子出发，沿右孩子一路压入刚才的栈
任一栈先耗尽仍未找到相等值，就返回 −1
```

## Solution

```java
import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    public int findLargestNumber(TreeNode root1, TreeNode root2) {
        Stack<TreeNode> stack1 = new Stack<>();
        Stack<TreeNode> stack2 = new Stack<>();
        pushNodeAndRightSubtreeToStack(stack1, root1);
        pushNodeAndRightSubtreeToStack(stack2, root2);
        while (!stack1.isEmpty() && !stack2.isEmpty()) {
            TreeNode node1 = stack1.peek();
            TreeNode node2 = stack2.peek();
            if (node1.val == node2.val) return node1.val;
            if (node1.val < node2.val) {
                stack2.pop();
                pushNodeAndRightSubtreeToStack(stack2, node2.left);
            } else {
                stack1.pop();
                pushNodeAndRightSubtreeToStack(stack1, node1.left);
            }
        }
        return -1;
    }

    private void pushNodeAndRightSubtreeToStack(Stack<TreeNode> stack, TreeNode root) {
        while (root != null) {
            stack.push(root);
            root = root.right;
        }
    }
}
```

## Signature

```java
public int findLargestNumber(TreeNode root1, TreeNode root2)
```

## Test cases

**Case 1**

```
Input:    root1 = [5, 3, 7]
Input:    root2 = [9, 5, 12, null, 7]
Expected: 7
```

**Case 2**

```
Input:    root1 = [10, 5, 15, 3, 7, 12, 18]
Input:    root2 = [20, 15, 25, 10, 18]
Expected: 18
```

**Case 3**

```
Input:    root1 = [9, 5, 12, 3, 7, 10]
Input:    root2 = [7, 3, 10, null, 5, null, 13]
Expected: 10
```
