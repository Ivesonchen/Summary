# Array Frequency Sort

| Field | Value |
| --- | --- |
| Company | Point72 |
| Difficulty | EASY |
| Topics | ARRAY, SORTING |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/point72/coding-questions/6a4fae8d665efda9311f5606/practice?questionId=6a4fae98665efda9311f5607 |

## Problem

*(This question is a variation of the LeetCode question [1636. Sort Array by Increasing Frequency](https://leetcode.com/problems/sort-array-by-increasing-frequency/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an array of integers `items`, sort the array so that values appearing **less frequently** come first. Among values with the **same frequency**, sort by value in **ascending** order.

**Constraints:**
- 1 ≤ `items.length` ≤ 2 × 10<sup>5</sup>
- 1 ≤ `items[i]` ≤ 10<sup>6</sup>

**Example 1:**
> **Input:** items = [8, 5, 5, 5, 5, 1, 1, 1, 4, 4]
> **Output:** [8, 4, 4, 1, 1, 1, 5, 5, 5, 5]
> **Explanation:** Sorting by frequency ascending then value ascending gives the following order:
> - 8 appears 1 time.
> - 4 appears 2 times.
> - 1 appears 3 times.
> - 5 appears 4 times.

**Example 2:**
> **Input:** items = [3, 1, 2, 2, 4]
> **Output:** [1, 3, 4, 2, 2]

**Example 3:**
> **Input:** items = [4, 5, 6, 5, 4, 3]
> **Output:** [3, 6, 4, 4, 5, 5]

## Signature

```java
public int[] itemsSort(int[] items)
```

## Test cases

**Case 1**

```
Input:    items = [8, 5, 5, 5, 5, 1, 1, 1, 4, 4]
Expected: [8, 4, 4, 1, 1, 1, 5, 5, 5, 5]
```

**Case 2**

```
Input:    items = [3, 1, 2, 2, 4]
Expected: [1, 3, 4, 2, 2]
```

**Case 3**

```
Input:    items = [4, 5, 6, 5, 4, 3]
Expected: [3, 6, 4, 4, 5, 5]
```

**Case 4**

```
Input:    items = [3, 1, 2]
Expected: [1, 2, 3]
```

**Case 5**

```
Input:    items = [7, 7, 7, 2, 5]
Expected: [2, 5, 7, 7, 7]
```

**Case 6**

```
Input:    items = [42]
Expected: [42]
```

**Case 7**

```
Input:    items = [5, 5, 5]
Expected: [5, 5, 5]
```
