# Maximum Interval Overlap Count

| Field | Value |
| --- | --- |
| Company | Netflix |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/netflix/coding-questions/68eda9b25abdefad4f6693bd/practice?questionId=68eda9cd5abdefad4f6693be |

## Problem

*(This question is a variation of the LeetCode question [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a list of **closed intervals** on the number line, where each interval is represented as a pair `[start, end]` and includes both endpoints. Two intervals **overlap at a point** if that point lies in both intervals.

Determine the **maximum** number of intervals that overlap at **any single point** on the number line.

**Constraints:**

* 1 ≤ `intervals.length` ≤ `$$10^5$$`
* `$$-10^9$$` ≤ `intervals[i][0]` ≤ `intervals[i][1]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** intervals = [[1, 3], [2, 5], [4, 6]]
> **Output:** 2
> **Explanation:** At point 2, the first two intervals [1, 3] and [2, 5] overlap. At point 4, the last two intervals [2, 5] and [4, 6] overlap. And no single point is covered by all three intervals.

**Example 2:**
> **Input:** intervals = [[1, 2], [3, 4], [5, 6]]
> **Output:** 1

**Example 3:**
> **Input:** intervals = [[1, 10], [2, 5], [3, 7], [8, 9]]
> **Output:** 3

## Signature

```java
public int maxOverlap(int[][] intervals)
```

## Test cases

**Case 1**

```
Input:    intervals = [[1, 3], [2, 5], [4, 6]]
Expected: 2
```

**Case 2**

```
Input:    intervals = [[1, 2], [3, 4], [5, 6]]
Expected: 1
```

**Case 3**

```
Input:    intervals = [[1, 10], [2, 5], [3, 7], [8, 9]]
Expected: 3
```

**Case 4**

```
Input:    intervals = [[1, 10], [5, 15], [10, 20], [15, 25]]
Expected: 3
```

**Case 5**

```
Input:    intervals = [[5, 5], [5, 5], [5, 5]]
Expected: 3
```

**Case 6**

```
Input:    intervals = [[100, 200]]
Expected: 1
```

**Case 7**

```
Input:    intervals = [[1, 1000], [2, 900], [3, 800], [4, 700]]
Expected: 4
```

**Case 8**

```
Input:    intervals = [[1, 2], [1, 3], [1, 4], [1, 5]]
Expected: 4
```

**Case 9**

```
Input:    intervals = [[8, 9], [2, 4], [6, 7], [1, 5]]
Expected: 2
```
