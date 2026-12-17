# Minimum Distance in N-ary Tree

| Field | Value |
| --- | --- |
| Company | Scaleai |
| Difficulty | HARD |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/scaleai/coding-questions/696eb85f920c39311a3992bd/practice?questionId=696eb8a4920c39311a3992be |

## Problem

*(This question is a variation of the LeetCode question [236. Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an **N-ary tree**. Each node in the tree contains a unique integer identifier `val` and a list of its child nodes. The tree is represented by its root node `root`. Each node is described by two fields:

* `val`: an integer that uniquely identifies the node.
* `children`: a list of nodes representing its direct descendants.

Given two integers, `a` and `b`, representing the values of two nodes in the tree, your task is to determine the **shortest distance** between these nodes. The distance is defined as the **minimum number of edges** that must be traversed to move from the node with value `a` to the node with value `b`. If either node is not present in the tree, return `-1`.

**Constraints:**

* The tree is valid, contains no cycles, and each node value is **distinct**.
* The number of nodes in the tree is in the range [1, 10<sup>4</sup>].
* All node values are unique 32-bit signed integers.

**Example 1:**

> **Input:** root = [1, 2, 3, 4, 5, null, 6, 7, 8, null, 9, 10, null, 11, null, null, null], a = 11, b = 9
> ```
>        1
>    /  |  |  \
>   2   3   4  5
> / | \    / \
> 6 7 8   9  10
>     |
>    11
> ```
> **Output:** 5
> **Explanation:** The shortest path is 11 → 8 → 2 → 1 → 4 → 9 (5 edges).

**Example 2:**

> **Input:** root = [1, 2, 3, 4, 5, null, 6, 7, 8, null, 9, 10, 11, null, null, null, null], a = 6, b = 10
> ```
>      1
>   / | | \
>  2  3 4  5
> /|\     / | \
> 6 7 8  9 10 11
> ```
> **Output:** 4

**Example 3:**

> **Input:** root = [1, 2, null, 3, 4, null, 5, null, 6, 7, null], a = 5, b = 7
> ```
>  1
>  |
>  2
> / \
> 3  4
> | / \
> 5 6 7
> ```
> **Output:** 4

## 推荐算法

**记录父节点，在两条向根路径上找最近公共祖先**

树上两点之间只有一条简单路径。沿第一条路径往根走，第一次碰到第二条路径的节点就是两支汇合处。路径以自身为下标零，因此汇合处在两条路径中的下标之和恰好是经过的边数。

树有 n 个节点。用哈希表记录父节点并查找共同祖先，平均时间 O(n)，空间 O(n)。

## 伪代码

```text
用栈从根遍历整棵树，记录每个孩子的父节点，并分别定位 a 和 b
任一目标不存在就返回 -1，两个目标存在且相同就返回 0
从两个目标各自向上走到根，按经过顺序记下两条路径
将第二条路径上所有节点的值放进集合
沿第一条路径从下向上找第一个也在集合中的值
返回这个值在两条路径中的下标之和
```

## Solution

```java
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
```
