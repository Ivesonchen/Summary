# Largest K Elements in Sliding Window

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/6907c9e9e1919109b6df11b7/practice?questionId=6910e7e971ea59cda5a81ac4 |

## Problem

*(This question is a variation of the LeetCode question [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an array of integers `nums` of size `n`, an integer `k`, and a window size `w`, find the **k largest** elements in each sliding window of size `w` as the window moves from left to right across the array.

A sliding window of size `w` starts at position `0` and moves one position at a time until it reaches the end of the array. 

Return a 2D list where each inner list contains the `k` largest elements found in the corresponding window. The order of elements within each inner list should be sorted in **descending** order.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- 1 ≤ `k` ≤ `w` ≤ `n`
- `$$-10^9$$` ≤ `nums[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** nums = [9, 8, 7, 6], k = 1, w = 2
> **Output:** [[9], [8], [7]]
> **Explanation:** 
> - Window 1 covers positions [0, 1]: elements [9, 8]. The largest element is 9.
> - Window 2 covers positions [1, 2]: elements [8, 7]. The largest element is 8.
> - Window 3 covers positions [2, 3]: elements [7, 6]. The largest element is 7.

**Example 2:**
> **Input:** nums = [1, 3, -1, -3], k = 2, w = 3
> **Output:** [[3, 1], [3, -1]]

**Example 3:**
> **Input:** nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 2, w = 3
> **Output:** [[3, 1], [3, -1], [5, -1], [5, 3], [6, 5], [7, 6]]

## Signature

```java
public List<List<Integer>> findTopKInSlidingWindow(List<Integer> nums, int k, int w)
```

## Test cases

**Case 1**

```
Input:    nums = [9, 8, 7, 6]
Input:    k = 1
Input:    w = 2
Expected: [[9], [8], [7]]
```

**Case 2**

```
Input:    nums = [1, 3, -1, -3]
Input:    k = 2
Input:    w = 3
Expected: [[3, 1], [3, -1]]
```

**Case 3**

```
Input:    nums = [1, 3, -1, -3, 5, 3, 6, 7]
Input:    k = 2
Input:    w = 3
Expected: [[3, 1], [3, -1], [5, -1], [5, 3], [6, 5], [7, 6]]
```

**Case 4**

```
Input:    nums = [1, 2, 3, 4, 5]
Input:    k = 3
Input:    w = 3
Expected: [[3, 2, 1], [4, 3, 2], [5, 4, 3]]
```

**Case 5**

```
Input:    nums = [5, 5, 5, 5, 1, 1, 2, 5]
Input:    k = 3
Input:    w = 4
Expected: [[5, 5, 5], [5, 5, 5], [5, 5, 1], [5, 2, 1], [5, 2, 1]]
```

**Case 6**

```
Input:    nums = [5, 4, 3, 2, 1]
Input:    k = 5
Input:    w = 5
Expected: [[5, 4, 3, 2, 1]]
```

**Case 7**

```
Input:    nums = [5, 1, 10, 3, 7]
Input:    k = 1
Input:    w = 5
Expected: [[10]]
```

**Case 8**

```
Input:    nums = [1, 2, 3, 4]
Input:    k = 1
Input:    w = 1
Expected: [[1], [2], [3], [4]]
```
