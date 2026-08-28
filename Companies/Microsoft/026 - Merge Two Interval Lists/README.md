# Merge Two Interval Lists 

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | TWO_POINTER |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67df682a06b62d81733ab892/practice?questionId=67df6ae706b62d81733ab893 |

## Problem

*(This question is a variation of the LeetCode question [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given two lists of intervals, where each interval is represented as a two-element array `[start, end]`. Each list contains non-overlapping intervals that are **sorted** by their start times. 

You are asked to merge these two lists into a single list of non-overlapping intervals. If intervals from different lists overlap, they should be combined into a single continuous interval.

**Constraints:**
- Both lists are sorted in non-descending order by the start time.
- There is no overlap within each individual list.

**Example 1:**
> **Input:** list1 = [[1, 5], [10, 14], [16, 18]], list2 = [[2, 6], [8, 10], [11, 20]]
> **Output:** [[1, 6], [8, 20]]
> **Explanation:** The intervals [1, 5] and [2, 6] are merged into [1, 6], while the remaining intervals combine to [8, 20].

**Example 2:**
> **Input:** list1 = [[0, 2], [5, 10], [13, 23], [24, 25]], list2 = [[1, 5], [8, 12], [15, 24], [25, 26]]
> **Output:** [[0, 12], [13, 26]]

**Example 3:**
> **Input:** list1 = [[0, 10]], list2 = [[20, 100]]
> **Output:** [[0, 10], [20, 100]]

## Signature

```java
public int[][] mergeLists(int[][] list1, int[][] list2)
```

## Test cases

**Case 1**

```
Input:    list1 = [[1, 5], [10, 14], [16, 18]]
Input:    list2 = [[2, 6], [8, 10], [11, 20]]
Expected: [[1, 6], [8, 20]]
```

**Case 2**

```
Input:    list1 = [[0, 2], [5, 10], [13, 23], [24, 25]]
Input:    list2 = [[1, 5], [8, 12], [15, 24], [25, 26]]
Expected: [[0, 12], [13, 26]]
```

**Case 3**

```
Input:    list1 = [[0, 10]]
Input:    list2 = [[20, 100]]
Expected: [[0, 10], [20, 100]]
```

**Case 4**

```
Input:    list1 = [[1, 3], [15, 18]]
Input:    list2 = [[2, 6], [8, 10]]
Expected: [[1, 6], [8, 10], [15, 18]]
```

**Case 5**

```
Input:    list1 = [[1, 2], [3, 4], [6, 7]]
Input:    list2 = [[2, 3], [3, 4], [4, 5]]
Expected: [[1, 5], [6, 7]]
```
