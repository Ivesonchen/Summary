# Merge N-ary Tree

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH, RECURSION |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/688b83823867670cfb89414b/practice?questionId=688b838d3867670cfb89414c |

## Problem

*(This question is a variation of the LeetCode question [617. Merge Two Binary Trees](https://leetcode.com/problems/merge-two-binary-trees/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Implement a function `mergeTrees(TreeNode root1, TreeNode root2)` that takes two **n-ary trees** and returns a new n-ary tree formed by merging them node by node. Each node contains an integer value and a list of children; children are aligned by their index in the `children` list. The merge rules are:

* If both trees have a node at the same position (0-based children array), the merged node's value is the sum of the two original values.
* If only one tree has a node at a position, the merged tree should include a copy of that entire subtree.

The definition of an n-ary tree node is below:
```java
class Node {
    int val;
    List<Node> children;
    ...
}
```

Return the root of the newly merged tree.

**Example 1:**
> **Input:** 
> * root1
> ```
>    1
>  / | \
> 2  3  5
> ```
> * root2
> ```
>   4
>   |
>   6
> ```
> **Output:**
> ```
>    5
>  / | \
>8  3  5
> ```
> **Explanation:** The merged root has value 1 + 4 = 5. Its first child becomes 2 + 6 = 8, and its other children remain the same as the first tree.
> <img src="https://res.cloudinary.com/algro/image/upload/v1754952261/production/post/688b83823867670cfb89414b/u1mgdvsyukm8tq1fqmzx.png" alt="" height="400" width="350" />

**Example 2:**
> **Input:** 
> * root1
> ```
>   1
>  / \
> 2   3
> ```
> * root2
> ```
>   2
>  / \
> 1   4
> ```
> **Output:**
> ```
>   3
>  / \
> 3   7
> ```

**Example 3:**

> **Input:**
> * root1
> ```
>   1
>  / \
> 2   3
>|   |
>4   5
>     |
>     7  
> ```
> * root2
> ```
>    2
>  / | \
> 1  4  9
> |  |
> 3  6
>    |
>    8
> ```
> **Output:** 
> ```
>    3
>  / | \
> 3  7  9
> |  |
> 7  11
>    |
>    15
> ```
