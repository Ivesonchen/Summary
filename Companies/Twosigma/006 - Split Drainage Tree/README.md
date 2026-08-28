# Split Drainage Tree

| Field | Value |
| --- | --- |
| Company | Twosigma |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | OA |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/twosigma/coding-questions/69878c70fedd959e9aa444a9/practice?questionId=6987a577fedd959e9aa444e4 |

## Problem

You are given a sewer drainage system shaped as a **rooted tree** with `n` nodes labeled from `0` to `n-1`. Water flows **upwards** from each node to the **root** node `0`, then exits the system.

The tree is described by two arrays:

- `parent` of length `n`, where `parent[i]` is the direct parent of node `i` (the next node water flows to). And `parent[0] ` is  `-1` because the root has no parent.

- `input` of length `n`, where `input[i]` is the amount of water that enters directly at node `i` (not including water coming from its children).

Your task is to split the system into two smaller parts by removing a single branch, such that the total flows in the resulting subtrees are as balanced as possible. Return the **minimum** achievable **absolute difference** between their total flows.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^3$$`
- 0 ≤ `input[i]` ≤ `$$10^3$$`

**Example 1:**
> **Input:** parent = [-1, 0, 0, 1, 1, 2], input = [1, 2, 2, 1, 1, 1]
> **Output:** 0
> **Explanation:**
> ```
>           0(1)
>          /     \
>       1(2)      2(2)
>      /   \        \
>   3(1)   4(1)     5(1)
> ```
> If we cut the edge above node 1:
> - The subtree rooted at 1 includes nodes {1, 3, 4}.
> - Water in this subtree: input[1] + input[3] + input[4] = 2 + 1 + 1 = 4.
> - Water in the rest: 1 + 2 + 1 = 4.
> - Difference: |4 - 4| = 0.
> This is the minimum possible difference.

**Example 2:**
> **Input:** parent = [-1, 0, 1], input = [1, 1, 1]
> **Output:** 1

**Example 3:**
> **Input:** parent = [-1, 0], input = [5, 5]
> **Output:** 0

## Signature

```java
public int drainagePartition(List<Integer> parent, List<Integer> input)
```

## Test cases

**Case 1**

```
Input:    parent = [-1, 0, 0, 1, 1, 2]
Input:    input = [1, 2, 2, 1, 1, 1]
Expected: 0
```

**Case 2**

```
Input:    parent = [-1, 0, 1]
Input:    input = [1, 1, 1]
Expected: 1
```

**Case 3**

```
Input:    parent = [-1, 0]
Input:    input = [5, 5]
Expected: 0
```

**Case 4**

```
Input:    parent = [-1, 0, 0, 0]
Input:    input = [0, 3, 3, 3]
Expected: 3
```

**Case 5**

```
Input:    parent = [-1, 0, 1, 2]
Input:    input = [1, 1, 1, 1]
Expected: 0
```

**Case 6**

```
Input:    parent = [-1, 0, 0, 1, 1, 2, 2, 3, 3]
Input:    input = [1, 2, 2, 1, 1, 1, 1, 1, 1]
Expected: 1
```

**Case 7**

```
Input:    parent = [-1]
Input:    input = [10]
Expected: 0
```
