# Minimum Triggers to Absorb All Balls

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | UNION_FIND |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69e938e6fbaf3da6418286ab/practice?questionId=69e939d0fbaf3da6418286b1 |

## Problem

You are given a list of ball coordinates `balls`, where `balls[i]` = [`$$x_i$$`, `$$y_i$$`] represents the position of the `$$i^{\text{th}}$$` ball on a 2D plane. Two balls **connect** if they are in the same row (same y-coordinate) or the same column (same x-coordinate), and their distance along the shared axis is **at most** `d`. Distance is measured as the absolute difference of coordinates along that axis.

You can remove one ball at a time. When you remove a ball, it and all balls connected to it through chain reactions are removed. Return the **minimum** number of operations needed to remove all balls.

**Constraints:**
- 1 ≤ `balls.length` ≤ `$$10^4$$`
- `$$-10^4$$` ≤ `$$x_i$$`, `$$y_i$$` ≤ `$$10^4$$`
- 0 ≤ `d` ≤ `$$10^4$$`
- All ball coordinates are unique (no two balls at the same position)

**Example 1:**
> **Input:** balls = [[0, 0], [0, 2], [0, 4], [5, 0]], d = 2
> **Output:** 2
> **Explanation:**  The chain reactions are analyzed as follows: 
> <img src="https://assets.hack2hire.com/post/69e938e6fbaf3da6418286ab/bfcf1ad8-b1dd-4604-9e6f-eac231e66765_20260428.png" alt="" height="200" width="380" />
> - Ball at (0, 0) and ball at (0, 2) are in the same column (x=0), and distance is 2 ≤ d=2, so they connect. 
> - Ball at (0, 2) and ball at (0, 4) are also in the same column, and the distance is 2, so they connect. 
> - Therefore, (0, 0), (0, 2), and (0, 4) form one connected component through transitive connections. Ball at (5, 0) is not connected to any other ball. We need 2 removals: one for the vertical chain and one for the isolated ball.

**Example 2:**
> **Input:** balls = [[1, 1], [3, 1]], d = 2
> **Output:** 1

**Example 3:**
> **Input:** balls = [[1, 1], [1, 2], [2, 2], [2, 3]], d = 1
> **Output:** 1

## Signature

```java
public int minTriggers(List<List<Integer>> balls, int d)
```

## Test cases

**Case 1**

```
Input:    balls = [[0, 0], [0, 2], [0, 4], [5, 0]]
Input:    d = 2
Expected: 2
```

**Case 2**

```
Input:    balls = [[1, 1], [3, 1]]
Input:    d = 2
Expected: 1
```

**Case 3**

```
Input:    balls = [[1, 1], [1, 2], [2, 2], [2, 3]]
Input:    d = 1
Expected: 1
```

**Case 4**

```
Input:    balls = [[0, 0], [0, 3]]
Input:    d = 2
Expected: 2
```

**Case 5**

```
Input:    balls = [[0, 0], [0, 4], [0, 7]]
Input:    d = 4
Expected: 1
```

**Case 6**

```
Input:    balls = [[0, 0], [0, 1], [2, 1]]
Input:    d = 0
Expected: 3
```

**Case 7**

```
Input:    balls = [[-3, 5], [-1, 5], [-1, 3], [1, 3]]
Input:    d = 2
Expected: 1
```

**Case 8**

```
Input:    balls = [[0, 0]]
Input:    d = 0
Expected: 1
```

**Case 9**

```
Input:    balls = []
Input:    d = 5
Expected: 0
```
