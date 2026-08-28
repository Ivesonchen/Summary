# Max Levels from Each Index

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | PREFIX_SUM |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69efd5d696981f58ae1f6dc6/practice?questionId=69efd5e296981f58ae1f6dc7 |

## Problem

You are designing a game with `n` levels arranged in sequence. You are given two integer arrays `layers` and `energy` of length `n`, and an integer `K` representing your starting energy.

When you begin from level `i`, you attempt levels `i`, `i+1`, `i+2`, ... in order. At each level `j`, you consume `layers[j]` energy. If your remaining energy is **at least** `energy[j]` after consuming, you pass the level and score one point; otherwise, you fail and immediately stop, unable to continue to any further levels.

Each run is independent: you always start with `K` energy regardless of which level you begin from.

Return an array of length `n` where `result[i]` is the number of consecutive levels you can pass when starting from level `i`.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- 0 ≤ `layers[i]`, `energy[i]` ≤ `$$10^6$$`
- 1 ≤ `K` ≤ `$$10^9$$`

**Example 1:**
> **Input:** layers = [3, 2, 4, 1], energy = [1, 3, 2, 1], K = 5
> **Output:** [1, 1, 0, 1]
> **Explanation:** We simulate each starting index with K = 5:
>  - Starting from index 0: consume 3 (remaining = 2, satisfies 2 ≥ 1, pass), 
>  - Then consume 2 (remaining = 0, fails 0 ≥ 3, stop). Score for index 0 is 1. 
>  - Applying the same rules to indices 1, 2, and 3 yields scores 1, 0, and 1, respectively.

**Example 2:**
> **Input:** layers = [1, 2, 3], energy = [0, 0, 0], K = 3
> **Output:** [2, 1, 1]

**Example 3:**
> **Input:** layers = [10, 10], energy = [5, 5], K = 1
> **Output:** [0, 0]

## Signature

```java
public int[] maxLevelsPassed(int[] layers, int[] energy, int K)
```

## Test cases

**Case 1**

```
Input:    layers = [3, 2, 4, 1]
Input:    energy = [1, 3, 2, 1]
Input:    K = 5
Expected: [1, 1, 0, 1]
```

**Case 2**

```
Input:    layers = [1, 2, 3]
Input:    energy = [0, 0, 0]
Input:    K = 3
Expected: [2, 1, 1]
```

**Case 3**

```
Input:    layers = [10, 10]
Input:    energy = [5, 5]
Input:    K = 1
Expected: [0, 0]
```

**Case 4**

```
Input:    layers = [1, 5, 1, 1]
Input:    energy = [0, 0, 0, 0]
Input:    K = 2
Expected: [1, 0, 2, 1]
```

**Case 5**

```
Input:    layers = [1, 1, 1, 100]
Input:    energy = [0, 0, 0, 50]
Input:    K = 5
Expected: [3, 2, 1, 0]
```

**Case 6**

```
Input:    layers = [10, 1, 1]
Input:    energy = [0, 0, 0]
Input:    K = 5
Expected: [0, 2, 1]
```

**Case 7**

```
Input:    layers = [5]
Input:    energy = [3]
Input:    K = 10
Expected: [1]
```

**Case 8**

```
Input:    layers = [1000000000, 1000000000]
Input:    energy = [1000000000, 1000000000]
Input:    K = 2000000000
Expected: [1, 1]
```
