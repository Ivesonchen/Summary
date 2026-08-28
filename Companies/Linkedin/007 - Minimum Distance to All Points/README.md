# Minimum Distance to All Points

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | MEDIUM |
| Topics | DIVIDE_AND_CONQUER |
| Interview stage | ONSITE, SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/688cdeffb6c09ad9a4fcc2cb/practice?questionId=688cdf12b6c09ad9a4fcc2cc |

## Problem

*(This question is a variation of the LeetCode question [296. Best Meeting Point](https://leetcode.com/problems/best-meeting-point/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A logistics company needs to choose a warehouse location along a straight highway to **minimize** total shipping distance. You are given an array of integers `nums`, where each element represents a candidate site's coordinate on this line. Implement the function that returns a two-element list `[x, totalDistance]`, where:

`x` is chosen from `nums` to **minimize** the total distance `totalDistance = Σ |x – nums[i]|` across all indices `i`.

**Constraints:**

* `$$1$$` ≤ `nums.length` ≤ `$$10^5$$`
* `$$–10^5$$` ≤ `nums[i]` ≤ `$$10^5$$`

**Example 1:**

> **Input:** nums = \[1, 3, 5, 2, 4]
> **Output:** \[3, 6]
> **Explanation:** Choosing x = 3 (the median of five points) yields |1 - 3| + |3 - 3| + |5 - 3| + |2 - 3| + |4 - 3| = 2 + 0 + 2 + 1 + 1 = 6, which is the smallest possible sum of distances.

**Example 2:**

> **Input:** nums = \[2, 2, 4, 4, 6, 6]
> **Output:** \[4, 8]

**Example 3:**

> **Input:** nums = \[42]
> **Output:** \[42, 0]

## Signature

```java
public int[] findMinDistancePoint(int[] nums)
```

## Test cases

**Case 1**

```
Input:    nums = [1, 3, 5, 2, 4]
Expected: [3, 6]
```

**Case 2**

```
Input:    nums = [2, 2, 4, 4, 6, 6]
Expected: [4, 8]
```

**Case 3**

```
Input:    nums = [42]
Expected: [42, 0]
```

**Case 4**

```
Input:    nums = [-5, -3, 0, 2, 7]
Expected: [0, 17]
```

**Case 5**

```
Input:    nums = [1, 1, 1, 5, 5, 5, 10, 10, 10]
Expected: [5, 27]
```
