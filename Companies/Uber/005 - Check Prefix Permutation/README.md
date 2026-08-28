# Check Prefix Permutation 

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69efd6ec96981f58ae1f6dce/practice?questionId=69efd6f096981f58ae1f6dcf |

## Problem

Given a permutation `p` of the integers from `1` to `n`, for each value `k` from `1` to `n`, determine whether there exists a contiguous subarray of `p` with exactly `k` elements that contains precisely the integers `1, 2, ..., k` in any order.

Return an integer array `result` of length `n`: For each `k` from `1` to `n`, the character at index `k - 1` is `1` if `k` is balanced and `0` otherwise.

**Constraints:**
- 1 ≤ `p.length` ≤ `$$10^5$$`
- 1 ≤ `p[i]` ≤ `n`
- All elements of `p` are **distinct** 

**Example 1:**
> **Input:** p = [2, 4, 1, 3]
> **Output:** [1, 0, 0, 1]
> **Explanation:**
> - k=1: value 1 is at index 2, forming a length-1 subarray on its own → 1
> - k=2: values {1, 2} sit at indices 2 and 0, span of 3 ≠ 2 → 0
> - k=3: values {1, 2, 3} sit at indices 0, 2, and 3, span of 4 ≠ 3 → 0
> - k=4: all four values span exactly indices 0..3, span of 4 = 4 → 1

**Example 2:**
> **Input:** p = [5, 3, 1, 2, 4]
> **Output:** [1, 1, 1, 1, 1]

**Example 3:**
> **Input:** p = [1, 3, 2, 4]
> **Output:** [1, 0, 1, 1]

## Signature

```java
public int[] checkPrefixPermutation(int[] p)
```

## Test cases

**Case 1**

```
Input:    p = [2, 4, 1, 3]
Expected: [1, 0, 0, 1]
```

**Case 2**

```
Input:    p = [5, 3, 1, 2, 4]
Expected: [1, 1, 1, 1, 1]
```

**Case 3**

```
Input:    p = [1, 3, 2, 4]
Expected: [1, 0, 1, 1]
```

**Case 4**

```
Input:    p = [2, 1]
Expected: [1, 1]
```

**Case 5**

```
Input:    p = [1, 2, 3, 4]
Expected: [1, 1, 1, 1]
```

**Case 6**

```
Input:    p = [3, 4, 1, 2]
Expected: [1, 1, 0, 1]
```

**Case 7**

```
Input:    p = [1]
Expected: [1]
```

**Case 8**

```
Input:    p = [3, 1, 4, 2, 5]
Expected: [1, 0, 0, 1, 1]
```
