# Level With Maximum Nodes in an N-ary Tree

| Field | Value |
| --- | --- |
| Company | Bloomberg |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/bloomberg/coding-questions/68dc07829736cfa4e90623e2/practice?questionId=68dc2e1c9736cfa4e906240c |

## Problem

Given the `root` of an N-ary tree, your task is to find the level with the **maximum** number of nodes. The levels are 1-indexed, with the root being at level 1. If there is a tie and multiple levels share the same maximum number of nodes, you should return the **smallest** such level number. If the input tree is empty, the function should return `0`.

An N-ary tree is a rooted tree where each node can have zero or more children.

> **Note**: The N-ary tree structure for the input is built using level-order traversal, where a `null` value separates groups of children belonging to different parents. This is the same serialization format used by LeetCode for N-ary trees.

**Constraints:**
- The number of nodes in the tree is in the range [0, `$$10^5$$`].
- The total number of children across all nodes is less than `$$10^5$$`.

**Example 1:**
> **Input:** root = [1, null, 2, 3, 4, null, 5, 6, null, null, 7, 8, null, null, 9, 10, null, 11]
> **Output:** 3
> **Explanation:** The tree can be visualized as follows:
> ```
>           1
>        /  |  \
>       2   3   4
>      / \     / \
>     5   6   7   8
>        / \   \
>       9  10  11
> ```
> - Level 1 has 1 node (1).
> - Level 2 has 3 nodes (2, 3, 4).
> - Level 3 has 4 nodes (5, 6, 7, 8).
> - Level 4 has 3 nodes (9, 10, 11).
> - Level 3 has the maximum number of nodes (4), so the output is 3.

**Example 2:**
> **Input:** root = [1, null, 2, null, 3, null, 4]
> **Output:** 1

**Example 3:**
> **Input:** root = [1, null, 3, 2, 4]
> **Output:** 2
