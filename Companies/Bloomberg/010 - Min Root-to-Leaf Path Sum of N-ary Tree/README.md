# Min Root-to-Leaf Path Sum of N-ary Tree

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | MEDIUM |
| Topics | RECURSION, DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68d84917ae12841706c1fc73/practice?questionId=68d849afae12841706c1fc74 |

## Problem

Given an N-ary tree, find the path from the root to any leaf that has the **minimum** sum of values. Return this minimum sum.

An N-ary tree is a tree in which each node can have an arbitrary number of children. A leaf is a node with no children. The path sum is calculated by adding the values of all nodes along a path from the root down to a leaf.

> **Note**: The N-ary tree structure for the input is built using level-order traversal, where a `null` value separates groups of children belonging to different parents. This is the same serialization format used by LeetCode for N-ary trees.

**Constraints:**

-   `$$-10^{5}$$` ≤ `node.value` ≤ `$$10^{\text{6}}$$`

**Example 1:**
> **Input:** root = [1, null, 2, 3, 4, 5, null, null, 6, 7, null, 8, null, 9, 10, null, null, 11, null, 12, null, 13, null, null, 14]
> **Output:** 3
> **Explanation:** The tree can be visualized as follows:
> ```
>             1
>       /   |   \   \
>      2    3    4    5
>          / \    |   / \
>         6   7   8   9  10
>             |   |   |      
>             11  12  13     
>             |
>             14
> ```
> The path 1 -> 2 has a sum of 1 + 2 = 3. This is the minimum sum among all possible root-to-leaf paths.

**Example 2:**
> **Input:** root = [10, null,  5, null, 1, null, -1]
> **Output:** 15

**Example 3:**
> **Input:** root = [1, null, 10, 20, 5, null, None, 1, 1, null]
> **Output:** 6
