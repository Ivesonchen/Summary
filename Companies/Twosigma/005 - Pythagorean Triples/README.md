# Pythagorean Triples

| Field | Value |
| --- | --- |
| Company | Twosigma |
| Difficulty | MEDIUM |
| Topics | BREADTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/twosigma/coding-questions/6987d348dce67a3d5ecc12bc/practice?questionId=6987d34fdce67a3d5ecc12bd |

## Problem

You are given an **undirected connected graph** that forms a tree with `n` nodes, labeled from `0` to `n - 1`. The graph is described by two integer arrays, `treeFrom` and `treeTo` (each of length `n - 1`), where each `treeFrom[i]` and `treeTo[i]` together specify an undirected edge between those two nodes.

For any two nodes `u` and `v`, the distance `dist(u, v)` is defined as the number of edges on the unique path connecting them.

You are also provided with three **distinct** nodes `x`, `y`, and `z`.

A node `i` is considered **special** if the distances from `i` to these three target nodes, `dist(i, x)`, `dist(i, y)`, and `dist(i, z)`, can form a ***Pythagorean Triple*.** Specifically, if these three distances are sorted in non-decreasing order as `(a, b, c)`, they must satisfy: `$$a^2 + b^2 = c^2$$`.

Return the total number of special nodes in the tree.

**Constraints:**
- The input defines a valid tree structure.
- `x`, `y`, and `z` are distinct valid node indices.

**Example 1:**
> **Input:** n = 10, treeFrom = [0, 0, 1, 1, 3, 3, 5, 7, 8], treeTo = [4, 1, 2, 3, 5, 7, 6, 8, 9], x = 4, y = 6, z = 9
> **Output:** 1
> **Explanation:** The tree can be visually represented as:
>
> ```
>          0
>         / \
>        4   1
>           / \
>          2   3
>             / \
>            5   7
>           /     \
>          6       8
>                   \
>                    9
> ```
> We calculate the distances from every node `i` to `x = 4`, `y = 6`, and `z = 9`.
> - For node `2`, the distances are:
>   - `dist(2, 4) = 3` (Path: 2 - 1 - 0 - 4)
>   - `dist(2, 6) = 4` (Path: 2 - 1 - 3 - 5 - 6)
>   - `dist(2, 9) = 5` (Path: 2 - 1 - 3 - 7 - 8 - 9)
> - Sorted distances: [3, 4, 5], which satisfy the condition `$$a^2 + b^2 = c^2$$`. And no other node satisfies the condition.

**Example 2:**
> **Input:** n = 9, treeFrom = [0, 1, 2, 3, 4, 5, 6, 7], treeTo = [1, 2, 3, 4, 5, 6, 7, 8], x = 3, y = 4, z = 5
> **Output:** 2

**Example 3:**
> **Input:** n = 5, treeFrom = [0, 0, 0, 0], treeTo = [1, 2, 3, 4], x = 1, y = 2, z = 3
> **Output:** 0

## Signature

```java
public int countPythagoreanTriples(int n, int[] treeFrom, int[] treeTo, int x, int y, int z)
```

## Test cases

**Case 1**

```
Input:    n = 10
Input:    treeFrom = [0, 0, 1, 1, 3, 3, 5, 7, 8]
Input:    treeTo = [4, 1, 2, 3, 5, 7, 6, 8, 9]
Input:    x = 4
Input:    y = 6
Input:    z = 9
Expected: 1
```

**Case 2**

```
Input:    n = 9
Input:    treeFrom = [0, 1, 2, 3, 4, 5, 6, 7]
Input:    treeTo = [1, 2, 3, 4, 5, 6, 7, 8]
Input:    x = 3
Input:    y = 4
Input:    z = 5
Expected: 2
```

**Case 3**

```
Input:    n = 5
Input:    treeFrom = [0, 0, 0, 0]
Input:    treeTo = [1, 2, 3, 4]
Input:    x = 1
Input:    y = 2
Input:    z = 3
Expected: 0
```

**Case 4**

```
Input:    n = 15
Input:    treeFrom = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13]
Input:    treeTo = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14]
Input:    x = 0
Input:    y = 1
Input:    z = 2
Expected: 1
```

**Case 5**

```
Input:    n = 31
Input:    treeFrom = [0, 1, 2, 3, 4, 0, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 0, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29]
Input:    treeTo = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30]
Input:    x = 5
Input:    y = 17
Input:    z = 30
Expected: 1
```

**Case 6**

```
Input:    n = 50
Input:    treeFrom = [0, 1, 2, 3, 4, 5, 6, 7, 0, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 0, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 3, 41, 10, 43, 44, 25, 46, 47, 48]
Input:    treeTo = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49]
Input:    x = 8
Input:    y = 23
Input:    z = 40
Expected: 1
```

**Case 7**

```
Input:    n = 23
Input:    treeFrom = [0, 1, 2, 3, 4, 5, 6, 7, 5, 9, 10, 11, 5, 13, 14, 15, 16, 2, 18, 7, 10, 21]
Input:    treeTo = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22]
Input:    x = 8
Input:    y = 12
Input:    z = 17
Expected: 1
```

**Case 8**

```
Input:    n = 13
Input:    treeFrom = [0, 1, 0, 3, 4, 0, 6, 7, 0, 9, 10, 2]
Input:    treeTo = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12]
Input:    x = 0
Input:    y = 1
Input:    z = 2
Expected: 3
```

**Case 9**

```
Input:    n = 30
Input:    treeFrom = [0, 0, 2, 3, 4, 1, 3, 6, 0, 2, 7, 5, 8, 4, 11, 12, 2, 13, 4, 16, 7, 13, 15, 2, 18, 23, 11, 17, 16]
Input:    treeTo = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29]
Input:    x = 1
Input:    y = 16
Input:    z = 20
Expected: 2
```
