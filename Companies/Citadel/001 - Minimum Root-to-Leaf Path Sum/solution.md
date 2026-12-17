# Minimum Root-to-Leaf Path Sum

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | BACKTRACKING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/6907c9a4e1919109b6df11b6/practice?questionId=6910bee571ea59cda5a81a94 |

## Problem

*(This question is a variation of the LeetCode question [112. Path Sum](https://leetcode.com/problems/path-sum/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given the `root` of a binary tree, where each node has an integer value, find the root-to-leaf pathwith the minimum sum.

A **root-to-leaf path** is defined as a sequence of nodes starting from the `root` and ending at any leaf node (a node with no children). The path sum is the sum of the values of all nodes along that path.

Return a list of integers representing the node values of the **minimum** sum path, in order from root to leaf. If multiple paths tie for the minimum sum, you may return any one of them.

**Constraints:**
- 1 ≤ The number of nodes ≤ `$$10^4$$`
- -1000 ≤ `Node.val` ≤ 1000

**Example 1:**
> **Input:** root = [5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1]
> **Output:** [5, 8, 4, 1]
> **Explanation:** There are four root-to-leaf paths in the tree:
> <img src="https://res.cloudinary.com/algro/image/upload/v1767459837/production/post/6907c9a4e1919109b6df11b6/scxcxklxtnedgymjz1wx.png" alt="" height="200" width="300" />
> - Path 5 → 4 → 11 → 7 has sum 27
> - Path 5 → 4 → 11 → 2 has sum 22
> - Path 5 → 8 → 13 has sum 26
> - Path 5 → 8 → 4 → 1 has sum 18
>
> The path [5, 8, 4, 1] has the minimum sum of 18.

**Example 2:**
> **Input:** root = [10, 5, -3, 3, 2, null, 11, 3, -2, null, 1]
> **Output:** [10, 5, 3, -2]

**Example 3:**
> **Input:** root = [1, 2, 3]
> **Output:** [1, 2]

## 推荐算法

**显式栈遍历二叉树，从最小和叶子沿父记录还原路径**

只在没有左右孩子的节点比较路径和，避免把缺失的孩子当成一条零费用路径。每条访问记录指向它的父记录，找到更好的叶子时只换一个引用。遍历完再还原一次路径，深链也无需递归。

节点数 n，树高 h。时间 O(n)，深度优先栈和仍需保留的父链共用 O(h) 空间，返回路径占 O(h)。

## 伪代码

```text
若根为空，返回空列表；否则把 (根, 根值, 无父记录) 压栈
最小和设为无穷，暂时没有最佳叶子
栈非空时取出一条记录
    若当前节点是叶子，且累计和严格更小，记住这条记录和它的和
    对存在的孩子先右后左压栈，使左边先访问
        新记录的和是当前和加孩子值，父记录指向当前记录
从最佳叶子沿父记录向上收集节点值，反转后返回根到叶子的序列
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
    private record Step(TreeNode node, int sum, Step parent) {}
    private int minSumFound;
    private List<Integer> minSumPath;

    public List<Integer> findMinPath(TreeNode root) {
        minSumFound = Integer.MAX_VALUE;
        minSumPath = new ArrayList<>();
        if (root != null) dfsHelper(root, 0, List.of());
        return minSumPath;
    }

    public void dfsHelper(TreeNode node, int currentSum, List<Integer> currentPath) {
        Deque<Step> stack = new ArrayDeque<>();
        stack.push(new Step(node, currentSum + node.val, null));
        Step best = null;
        while (!stack.isEmpty()) {
            Step step = stack.pop();
            TreeNode here = step.node();
            if (here.left == null && here.right == null && step.sum() < minSumFound) {
                best = step;
                minSumFound = step.sum();
            }
            if (here.right != null) stack.push(new Step(here.right, step.sum() + here.right.val, step));
            if (here.left != null) stack.push(new Step(here.left, step.sum() + here.left.val, step));
        }
        if (best != null) {
            List<Integer> path = new ArrayList<>();
            for (Step p = best; p != null; p = p.parent()) path.add(p.node().val);
            Collections.reverse(path);
            minSumPath = new ArrayList<>(currentPath);
            minSumPath.addAll(path);
        }
    }
}
```

## Signature

```java
public List<Integer> findMinPath(TreeNode root)
```

## Test cases

**Case 1**

```
Input:    root = [5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1]
Expected: [5, 8, 4, 1]
```

**Case 2**

```
Input:    root = [10, 5, -3, 3, 2, null, 11, 3, -2, null, 1]
Expected: [10, 5, 3, -2]
```

**Case 3**

```
Input:    root = [1, 2, 3]
Expected: [1, 2]
```

**Case 4**

```
Input:    root = [-10]
Expected: [-10]
```

**Case 5**

```
Input:    root = [1, 2, null, 3, null, 4, null]
Expected: [1, 2, 3, 4]
```

**Case 6**

```
Input:    root = [-1, -2, -3, -4, -5, null, null]
Expected: [-1, -2, -5]
```
