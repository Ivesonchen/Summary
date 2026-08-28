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
