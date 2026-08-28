# Minimum Absolute Difference Pairs

| Field | Value |
| --- | --- |
| Company | Tesla |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/tesla/coding-questions/69cac65eff3ebde766ced9a4/practice?questionId=69cac664ff3ebde766ced9a5 |

## Problem

*(This question is a variation of the LeetCode question [1200. Minimum Absolute Difference](https://leetcode.com/problems/minimum-absolute-difference/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

In distributed systems, network latency values are monitored to detect closely matched delays. You are given an integer array `latencies` representing a set of observed latency values. Find all pairs of values in the array whose absolute difference equals the **minimum** absolute difference among all possible pairs.

Each pair `[a, b]` must satisfy `a ≤ b`, and the result must be sorted in **ascending** order by the first element of each pair. Pairs are formed from two elements at **different positions**, so duplicate values can yield a pair with zero difference.

**Constraints:**
- 2 ≤ `latencies.length` ≤ 10<sup>5</sup>
- 0 ≤ `latencies[i]` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** latencies = [4, 2, 6, 8]
> **Output:** [[2, 4], [4, 6], [6, 8]]
> **Explanation:** The minimum absolute difference among all pairs in the array is 2. The pairs that achieve this minimum are [2, 4], [4, 6], and [6, 8], returned in ascending order by their first element.

**Example 2:**
> **Input:** latencies = [3, 7]
> **Output:** [[3, 7]]

**Example 3:**
> **Input:** latencies = [1, 5, 6, 10]
> **Output:** [[5, 6]]

## Signature

```java
public List<List<Integer>> findMinDiffPairs(int[] latencies)
```

## Test cases

**Case 1**

```
Input:    latencies = [4, 2, 6, 8]
Expected: [[2, 4], [4, 6], [6, 8]]
```

**Case 2**

```
Input:    latencies = [3, 7]
Expected: [[3, 7]]
```

**Case 3**

```
Input:    latencies = [1, 5, 6, 10]
Expected: [[5, 6]]
```

**Case 4**

```
Input:    latencies = [1, 3, 3, 5]
Expected: [[3, 3]]
```

**Case 5**

```
Input:    latencies = [2, 2, 2]
Expected: [[2, 2], [2, 2]]
```

**Case 6**

```
Input:    latencies = [1, 3, 5, 7]
Expected: [[1, 3], [3, 5], [5, 7]]
```

**Case 7**

```
Input:    latencies = [10, 5, 3, 8, 1]
Expected: [[1, 3], [3, 5], [8, 10]]
```

**Case 8**

```
Input:    latencies = [1, 100, 200, 201, 300]
Expected: [[200, 201]]
```
