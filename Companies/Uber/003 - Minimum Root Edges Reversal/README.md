# Minimum Root Edges Reversal

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69f1384b96981f58ae1f7686/practice?questionId=69f1384f96981f58ae1f7687 |

## Problem

You are given a directed tree with `n` nodes labeled from `1` to `n`. The tree contains `n - 1` directed edges, where the `$$i^{\text{th}}$$` edge points from `from[i]` to `to[i]`.

You may choose any node as the **root**. After choosing the root, you may reverse some edges so that every edge points **away from the root**.

Return the minimum number of edge reversals needed over all possible choices of the root.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- 1 ≤ `from[i]`, `to[i]` ≤ `n`
- There is at most one edge between any two nodes

**Example 1:**
> **Input:** n = 4, from = [1, 2, 3], to = [4, 4, 4]
> **Output:** 2
> **Explanation:** Choosing node 2 as the root keeps edge 2 → 4 intact but requires reversing 1 → 4 and 3 → 4, yielding 2 reversals. No root choice achieves fewer than 2 reversals.
> <img src="https://assets.hack2hire.com/post/69f1384b96981f58ae1f7686/e69a42e0-404b-4b52-b5de-dc5bd8ae4731_20260505.png" alt="" height="300" width="450" />

**Example 2:**
> **Input:** n = 1, from = [], to = []
> **Output:** 0

**Example 3:**
> **Input:** n = 6, from = [1, 3, 4, 3, 6], to = [2, 1, 3, 5, 5]
> **Output:** 1

## Signature

```java
public int minimumReversal(int gNodes, int[] gFrom, int[] gTo)
```

## Test cases

**Case 1**

```
Input:    gNodes = 4
Input:    gFrom = [1, 2, 3]
Input:    gTo = [4, 4, 4]
Expected: 2
```

**Case 2**

```
Input:    gNodes = 1
Input:    gFrom = []
Input:    gTo = []
Expected: 0
```

**Case 3**

```
Input:    gNodes = 6
Input:    gFrom = [1, 3, 4, 3, 6]
Input:    gTo = [2, 1, 3, 5, 5]
Expected: 1
```

**Case 4**

```
Input:    gNodes = 4
Input:    gFrom = [4, 3, 2]
Input:    gTo = [3, 2, 1]
Expected: 0
```

**Case 5**

```
Input:    gNodes = 4
Input:    gFrom = [2, 3, 4]
Input:    gTo = [1, 1, 1]
Expected: 2
```

**Case 6**

```
Input:    gNodes = 4
Input:    gFrom = [1, 3, 4]
Input:    gTo = [2, 2, 3]
Expected: 1
```

**Case 7**

```
Input:    gNodes = 2
Input:    gFrom = [2]
Input:    gTo = [1]
Expected: 0
```
