# Largest Group of Mutual Strangers

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING, GRAPH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/69ae2fa04b133b6a8f3a7343/practice?questionId=69ae2fec4b133b6a8f3a7345 |

## Problem

You are given `n` people labeled from `0` to `n - 1`. Some pairs of people know each other directly. These relationships are given as a list `connections`, where each element `[a, b]` means person `a` and person `b` know each other.

The relationships satisfy the following conditions:

- Every person can be reached from any other person through a chain of acquaintances.
- The total number of pairs in connections is exactly `n - 1`.
- There are no redundant relationships (no closed loops).

Your task is to select the largest possible group of people such that no two selected people know each other directly.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- `connections.length` is `n - 1`

**Example 1:**
> **Input:** n = 5, connections = [[0, 1], [0, 2], [1, 3], [1, 4]]
> **Output:** 3
> **Explanation:** One valid choice is people 2, 3, and 4. No two of them are directly connected.
> <img src="https://res.cloudinary.com/algro/image/upload/v1773982416/production/post/69ae2fa04b133b6a8f3a7343/c2d74rwq4ckoysnqe7k6.png" alt="" height="300" width="430" />

**Example 2:**
> **Input:** n = 3, connections = [[0, 1], [1, 2]]
> **Output:** 2

**Example 3:**
> **Input:** n = 1, connections = []
> **Output:** 1

## Signature

```java
public int largestGroup(int n, int[][] connections)
```

## Test cases

**Case 1**

```
Input:    n = 5
Input:    connections = [[0, 1], [0, 2], [1, 3], [1, 4]]
Expected: 3
```

**Case 2**

```
Input:    n = 3
Input:    connections = [[0, 1], [1, 2]]
Expected: 2
```

**Case 3**

```
Input:    n = 1
Input:    connections = []
Expected: 1
```

**Case 4**

```
Input:    n = 2
Input:    connections = [[0, 1]]
Expected: 1
```

**Case 5**

```
Input:    n = 6
Input:    connections = [[0, 1], [0, 2], [0, 3], [0, 4], [0, 5]]
Expected: 5
```

**Case 6**

```
Input:    n = 7
Input:    connections = [[0, 1], [1, 2], [2, 3], [3, 4], [4, 5], [5, 6]]
Expected: 4
```

**Case 7**

```
Input:    n = 10
Input:    connections = [[0, 1], [0, 2], [1, 3], [1, 4], [2, 5], [2, 6], [3, 7], [4, 8], [6, 9]]
Expected: 5
```
