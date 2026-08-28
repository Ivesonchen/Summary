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
