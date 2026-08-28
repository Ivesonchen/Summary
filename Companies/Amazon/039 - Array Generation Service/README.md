# Array Generation Service

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67887337402dc47b67a14941/practice?questionId=678876fe402dc47b67a14944 |

## Problem

Your project team needs an array generator service to support software testing. The service must generate an integer array, `S`, based on specific rules and input parameters:

- `arr[n]` is an array of `n` positive integers.
- `state` is a string of length `n` containing characters '0' or '1'.
  - If `state[i] = '1'`: `arr[i]` is available.
  - If `state[i] = '0'`: `arr[i]` is blocked.

The process of generating `S` is performed exactly `m` times:
1. Choose any available `arr[i]` (where `state[i] = '1'`) and append it to `S`. The same element can be chosen multiple times.
2. For all indices where `state[i] = '0'` and `state[i-1] = '1'`, change `state[i]` to '1'.

Create the **lexicographically largest** sequence `S` after `m` operations.
**Constraints:**
- 1 ≤ n ≤ 1000
- 1 ≤ m ≤ 1000
- 1 ≤ arr[i] ≤ `$$10^5$$`
- `state` consists of '0' and '1' only.

**Example 1:**

> **Input:** arr = [5, 3, 4, 6], state = "1100", m = 5
> **Output:** [5, 5, 6, 6, 6] 
> **Explanation:** 
> | Operation | Available Elements (state) | Largest Element Chosen | Updated State | S (Result)      |
> |-----------|-----------------------------|-------------------------|---------------|-----------------|
> | 1         | 5, 3 ("1100")               | 5                       | "1110"        | [5]             |
> | 2         | 5, 3, 4 ("1110")            | 5                       | "1111"        | [5, 5]          |
> | 3         | 5, 3, 4, 6 ("1111")         | 6                       | "1111"        | [5, 5, 6]       |
> | 4         | 5, 3, 4, 6 ("1111")         | 6                       | "1111"        | [5, 5, 6, 6]    |
> | 5         | 5, 3, 4, 6 ("1111")         | 6                       | "1111"        | [5, 5, 6, 6, 6] |

**Example 2:**

> **Input:** arr = [9, 1, 7, 5], state = "1010", m = 6
> **Output:** [9, 9, 9, 9, 9, 9] 

**Example 3:**

> **Input:** arr = [2, 4, 3, 1], state = "1001", m = 4
> **Output:** [2, 4, 4, 4]

## Signature

```java
public int[] arrayGeneratorService(int[] arr, String state, int m)
```

## Test cases

**Case 1**

```
Input:    arr = [5, 3, 4, 6]
Input:    state = "1100"
Input:    m = 5
Expected: [5, 5, 6, 6, 6]
```

**Case 2**

```
Input:    arr = [9, 1, 7, 5]
Input:    state = "1010"
Input:    m = 6
Expected: [9, 9, 9, 9, 9, 9]
```

**Case 3**

```
Input:    arr = [2, 4, 3, 1]
Input:    state = "1001"
Input:    m = 4
Expected: [2, 4, 4, 4]
```

**Case 4**

```
Input:    arr = [8, 6, 5, 7]
Input:    state = "0110"
Input:    m = 7
Expected: [6, 7, 7, 7, 7, 7, 7]
```

**Case 5**

```
Input:    arr = [10, 2, 6, 8]
Input:    state = "1011"
Input:    m = 8
Expected: [10, 10, 10, 10, 10, 10, 10, 10]
```
