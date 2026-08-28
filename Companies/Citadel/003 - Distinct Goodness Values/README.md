# Distinct Goodness Values 

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | BIT_MANIPULATION |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68f56225577eec16d6b9c927/practice?questionId=68fd2b2247bea664c0bba304 |

## Problem

You are given an integer array `arr`. We define two concepts:

- The **goodness** of a sequence is the **bitwise-OR** of its elements. The goodness of an empty sequence is `0`.
- A **strictly increasing subsequence** is a subsequence where each element is strictly greater than the previous one.
    - An empty sequence is also considered to be strictly increasing. 

Your task is to find all possible **distinct** goodness values that can be obtained from any strictly increasing subsequence of the given `arr`. The final result should be an array of these goodness values, sorted in non-decreasing order.

**Constraints:**
- 1 ≤ `arr.length` ≤ 10<sup>4</sup>
- 0 ≤ `arr[i]` < 1024

**Example 1:**
> **Input:** arr = [4, 2, 4, 1]
> **Output:** [0, 1, 2, 4, 6]
> **Explanation:** The distinct goodness values are derived from various strictly increasing subsequences:
> - [] → goodness = 0
> - [1] → goodness = 1
> - [2] → goodness = 2
> - [4] → goodness = 4
> - [2, 4] → goodness = 2 | 4 = 6, because 010 | 100 = 110.

**Example 2:**
> **Input:** arr = [3, 2, 4, 6]
> **Output:** [0, 2, 3, 4, 6, 7]

**Example 3:**
> **Input:** arr = [5]
> **Output:** [0, 5]

## Signature

```java
public List<Integer> distinctGoodnessValues(List<Integer> arr)
```

## Test cases

**Case 1**

```
Input:    arr = [4, 2, 4, 1]
Expected: [0, 1, 2, 4, 6]
```

**Case 2**

```
Input:    arr = [3, 2, 4, 6]
Expected: [0, 2, 3, 4, 6, 7]
```

**Case 3**

```
Input:    arr = [5]
Expected: [0, 5]
```

**Case 4**

```
Input:    arr = [8, 6, 4, 2]
Expected: [0, 2, 4, 6, 8]
```

**Case 5**

```
Input:    arr = [1, 2, 4, 8]
Expected: [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15]
```

**Case 6**

```
Input:    arr = [5, 5, 5]
Expected: [0, 5]
```

**Case 7**

```
Input:    arr = [0, 1, 2, 3]
Expected: [0, 1, 2, 3]
```

**Case 8**

```
Input:    arr = [7, 3, 5, 1, 6]
Expected: [0, 1, 3, 5, 6, 7]
```
