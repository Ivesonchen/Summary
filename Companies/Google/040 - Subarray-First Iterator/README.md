# Subarray-First Iterator

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | EASY |
| Topics | ARRAY, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/677be9f75cbaff553b53b067/practice?questionId=677bf4df5cbaff553b53b068 |

## Problem

Given two integer arrays, `a` and `b`. Design a custom iterator that iterates through the elements in the following order:
1. First, yield all elements from array `b` in their original order.
2. Then, yield the remaining elements from array `a` that are not present in array `b`, maintaining their original order from `a`.

Note that
- All elements from `b` are prioritized and appear first in the iteration.
- The relative order of elements from both arrays is preserved.

**Constraints:**
- `$$1 \leq \text{a.length} \leq 10^5$$`
- `$$1 \leq \text{b.length} \leq a.length$$`
- `$$0 \leq \text{a[i]}, \text{b[i]} \leq 10^9$$`

**Example 1:**
> **Input:** a = [1, 2, 3, 4, 5], b = [3, 5]
**Output:** [3, 5, 1, 2, 4]
**Explanation:** The iterator first outputs 3 and 5 from `b`, then yields the remaining elements of `a` [1, 2, 4].

**Example 2:**
> **Input:** a = [10, 20, 30, 40], b = [20, 50]
**Output:** [20, 50, 10, 30, 40]

**Example 3:**
> **Input:** a = [7, 8, 9], b = [1, 2, 3]
**Output:** [1, 2, 3, 7, 8, 9]

## Test cases

**Case 1**

```
Input:    arg0 = [1, 2, 3, 4, 5]
Input:    arg1 = [3, 5]
Expected: [3, 5, 1, 2, 4]
```

**Case 2**

```
Input:    arg0 = [10, 20, 30, 40]
Input:    arg1 = [20, 40]
Expected: [20, 40, 10, 30]
```

**Case 3**

```
Input:    arg0 = [7, 8, 9]
Input:    arg1 = [1, 2, 3]
Expected: [1, 2, 3, 7, 8, 9]
```

**Case 4**

```
Input:    arg0 = [1, 1, 2, 2]
Input:    arg1 = [2, 2]
Expected: [2, 2, 1, 1]
```
