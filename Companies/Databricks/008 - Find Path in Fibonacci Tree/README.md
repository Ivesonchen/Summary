# Find Path in Fibonacci Tree

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | HARD |
| Topics | BINARY_TREE, RECURSION |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/685303ac1af0034b3227652d/practice?questionId=685303fe1af0034b3227652e |

## Problem

*(This question is a variation of the LeetCode question [2096. Step-By-Step Directions From a Binary Tree Node to Another](https://leetcode.com/problems/step-by-step-directions-from-a-binary-tree-node-to-another/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A **Fibonacci tree** is a binary tree defined recursively. For a tree of order `$$n$$` (denoted as `$$Fn(n)$$`), the left subtree is `$$Fn(n - 2)$$` and the right subtree is `$$Fn(n - 1)$$`. Below is an example of a Fibonacci tree of order 3.

<img src="https://res.cloudinary.com/algro/image/upload/v1750279667/production/post/685303ac1af0034b3227652d/sv9h647l8iviokivoxjm.jpg" alt="" height="300" width="260" />

Given a Fibonacci tree of a specific order `order`, its nodes are labeled in [pre-order traversal](https://en.wikipedia.org/wiki/Tree_traversal#Pre-order,_NLR) starting from `0` to `n - 1`, where `n` is the total number of nodes in the tree. And given two node labels, `source` and `dest`, return the path from `source` to `dest` as a string of directional moves:

* **'L'**: move from a node to its left child
* **'R'**: move from a node to its right child
* **'U'**: move from a node to its parent

**Constraints:**

* 2 ≤ `order`≤ 10
* 0 ≤ `source`, `dest` ≤ `n - 1`

**Example 1:**

> **Input:** order = 5, source = 5, dest = 7
> **Output:** "UUURL"
> **Explanation:**
> <img src="https://res.cloudinary.com/algro/image/upload/v1750280191/production/post/685303ac1af0034b3227652d/cpgouqtsdlwhlvr9tghs.jpg" alt="" height="400" width="900" />
> The Fibonacci tree of order 5 and its corresponding pre-order labeled version are shown above. The path from node 5 to node 7 is:
> - 5 → parent 3 ("U")
> - 3 → parent 1 ("U")
> - 1 → parent 0 ("U")
> - 0 → right child 6 ("R")
> - 6 → left child 7 ("L")  

**Example 2:**

> **Input:** order = 4, source = 8, dest = 3
> **Output:** "UUULR"

**Example 3:**

> **Input:** order = 5, source = 4, dest = 13
> **Output:** "UUURRRL"

## Signature

```java
public String findPath(int order, int source, int dest)
```

## Test cases

**Case 1**

```
Input:    order = 5
Input:    source = 5
Input:    dest = 7
Expected: "UUURL"
```

**Case 2**

```
Input:    order = 4
Input:    source = 8
Input:    dest = 3
Expected: "UUULR"
```

**Case 3**

```
Input:    order = 5
Input:    source = 4
Input:    dest = 13
Expected: "UUURRRL"
```

**Case 4**

```
Input:    order = 2
Input:    source = 2
Input:    dest = 1
Expected: "UL"
```

**Case 5**

```
Input:    order = 4
Input:    source = 3
Input:    dest = 3
Expected: ""
```
