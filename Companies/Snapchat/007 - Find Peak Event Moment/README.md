# Find Peak Event Moment

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/69279c3a9c0536c47b291a7f/practice?questionId=69279ce99c0536c47b291a80 |

## Problem

*(This question is a variation of the LeetCode question [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are organizing an exclusive event where each guest's attendance is tracked by their entry and exit times. For every guest, you are given a pair `[entry, exit)`, indicating that this guest is present at every integer time `t` such that  `entry ≤ t < exit`.

Given a list `times` representing the attendance intervals of all guests, your task is to find the **earliest** time at which the **maximum** number of guests are present **simultaneously**.

Return the **earliest** time when this maximum attendance occurs.

**Constraints:**
- 1 ≤ `times.length` ≤ `$${10^5}$$`
- 0 ≤ `entry` < `exit` ≤ `$$10^9$$` for every `times[i]`

**Example 1:**
> **Input:** times = [[1, 3], [2, 4]]
> **Output:** 2
> **Explanation:**
> - At time 1, guest 0 is present.
> - At time 2, both guests are present (maximum of 2).
> - At time 3, only guest 1 remains.

**Example 2:**
> **Input:** times = [[1, 4], [2, 5], [9, 12], [5, 9]]
> **Output:** 2

**Example 3:**
> **Input:** times = [[5, 10], [10, 15], [10, 20]]
> **Output:** 10

## Signature

```java
public int findPeakMoment(int[][] times)
```

## Test cases

**Case 1**

```
Input:    times = [[1, 3], [2, 4]]
Expected: 2
```

**Case 2**

```
Input:    times = [[1, 4], [2, 5], [9, 12], [5, 9]]
Expected: 2
```

**Case 3**

```
Input:    times = [[5, 10], [10, 15], [10, 20]]
Expected: 10
```

**Case 4**

```
Input:    times = [[1, 5], [2, 6], [3, 7], [4, 8], [10, 15]]
Expected: 4
```

**Case 5**

```
Input:    times = [[0, 100], [10, 90], [20, 80], [30, 70], [40, 60]]
Expected: 40
```

**Case 6**

```
Input:    times = [[5, 10]]
Expected: 5
```

**Case 7**

```
Input:    times = [[1, 2], [3, 4], [5, 6]]
Expected: 1
```

**Case 8**

```
Input:    times = [[5, 10], [5, 15], [5, 20]]
Expected: 5
```
