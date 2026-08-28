# Split Stay Booking

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | HARD |
| Topics | GREEDY |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68baf382b5314dcd938cba01/practice?questionId=68baf390b5314dcd938cba02 |

## Problem

You are designing a booking planner for a vacation rental platform. There are `n` listings, each identified by an index from `0` to `n - 1`. Each listing provides a set of available days.

A user requests to book a **consecutive date** range from `start` to `end` (inclusive). Your task is to return **all possible ways** to fully cover the date range using either:

* **A single listing:** The entire range is covered by one listing. 
* **A split stay between two different listings:** The user stays at listing `i` for a contiguous prefix segment and then switches once to listing `j` for the remaining contiguous suffix segment. The switch can happen **only once**, and the combined stays must cover the whole range, with no gaps or overlaps.

In addition, your platform should prioritize displaying a single listing option whenever possible. Only consider split-stay options if there is no single listing that covers the entire requested date range.

You may return the result in any order, but must in the format below:
- If there is a single-listing option, return each option as `[i]`. 
- If a split-stay is required, return each option as `[i, j]`.

**Constraints:**

* 1 ≤ `listings.length` ≤ 1000
* For each listing, the available day is between 1 to 365.
* 1 ≤ `start` < ` end` ≤ 1000

**Example 1:**
> **Input:** listings = \[\[1, 2, 3, 6, 7, 10, 11], \[3, 4, 5, 6, 8, 9, 10, 13], \[7, 8, 9, 10, 11]], start = 3, end = 11
> **Output:** \[\[1, 2]]
> **Explanation:** No single listing covers all days from 3 to 11. However, listing 1 (0-indexed) covers days 3 to 6, and listing 2 covers days 7 to 11. The user can stay at listing 1 first, then switch to listing 2 for the reminder.

**Example 2:**

> **Input:** listings = \[\[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11], \[3, 4, 5, 6, 7, 8, 9, 10, 11], \[5, 6, 7, 8, 9, 10, 11]], start = 3, end = 11
> **Output:** \[\[0], \[1]]

**Example 3:**

> **Input:** listings = \[\[1, 2, 3, 4, 5], \[3, 4, 5, 6, 7], \[5, 6, 7, 8, 9], \[7, 8, 9, 10, 11]], start = 3, end = 9
> **Output:** \[\[1, 2], \[0, 2], \[1, 3]]

## Signature

```java
public List<List<Integer>> splitStayCombinations(List<List<Integer>> listings, int start, int end)
```

## Test cases

**Case 1**

```
Input:    listings = [[1, 2, 3, 6, 7, 10, 11], [3, 4, 5, 6, 8, 9, 10, 13], [7, 8, 9, 10, 11]]
Input:    start = 3
Input:    end = 11
Expected: [[1, 2]]
```

**Case 2**

```
Input:    listings = [[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11], [3, 4, 5, 6, 7, 8, 9, 10, 11], [5, 6, 7, 8, 9, 10, 11]]
Input:    start = 3
Input:    end = 11
Expected: [[0], [1]]
```

**Case 3**

```
Input:    listings = [[1, 2, 3, 4, 5], [3, 4, 5, 6, 7], [5, 6, 7, 8, 9], [7, 8, 9, 10, 11]]
Input:    start = 3
Input:    end = 9
Expected: [[1, 2], [0, 2], [1, 3]]
```

**Case 4**

```
Input:    listings = [[1, 2, 3], [7, 8, 9], [12, 13, 14]]
Input:    start = 4
Input:    end = 6
Expected: []
```

**Case 5**

```
Input:    listings = [[1, 3, 5], [2, 3, 4], [3, 6, 7]]
Input:    start = 3
Input:    end = 3
Expected: [[0], [1], [2]]
```

**Case 6**

```
Input:    listings = [[1, 2, 3, 4, 5, 6], [4, 5, 6, 7, 8, 9], [1, 2, 3, 7, 8, 9, 10], [5, 6, 7, 8, 9, 10, 11]]
Input:    start = 2
Input:    end = 8
Expected: [[0, 1], [1, 2], [0, 2], [0, 3]]
```

**Case 7**

```
Input:    listings = [[1, 2, 3, 4, 5, 6, 7, 8, 9, 10], [11, 12, 13, 14, 15, 16, 17, 18, 19, 20]]
Input:    start = 5
Input:    end = 15
Expected: [[0, 1]]
```

**Case 8**

```
Input:    listings = [[1, 3, 5, 7, 9], [2, 4, 6, 8, 10], [1, 2, 3, 4, 5]]
Input:    start = 1
Input:    end = 5
Expected: [[2]]
```
