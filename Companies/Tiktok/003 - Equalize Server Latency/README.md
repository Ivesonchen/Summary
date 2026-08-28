# Equalize Server Latency

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH, BINARY_TREE |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/6810271f2590daeb41a329e5/practice?questionId=68102bc42590daeb41a329e6 |

## Problem

A server network is structured as a **perfect binary tree** with `n` nodes (servers), numbered from 0 to `n - 1`. A perfect binary tree means every non‐leaf node has exactly two children, and all leaf nodes lie at the same depth. Each server is connected to its parent with the following configuration:

- For any server `i`, its parent is `floor((i - 1) / 2)`. Here, `floor(x)` denotes the greatest integer less than or equal to x.
- A server `i` may have children at indices `2 * i + 1` and `2 * i + 2` (if those indices are < `n`).
- The root server (server 0) has no parent. And requests are handled in the root server first, then passed down to its child servers. 
- The latency cost between server `i` and its parent is defined as the time taken for data to travel along the edge between them and is given by `latency[i-1]` for `i` greater than 1.
- The latency from the root server to any leaf server is the sum of the latencies along the path from the root to that server.

Currently, different root‐to‐leaf paths may have differing total latencies. You may only increase individual edge latencies (never decrease). Determine the **minimum** total amount of additional latency you must add (across all edges) so that every leaf in the tree ends up at the same total latency from the root.

Given the number of servers `n`, and an integer array `latency`, where each element represents the latency cost of an edge between two nodes starting from level 1 of a binary tree, return the **minimum additional latency** required to make the total latency from the root to each leaf server equal.

**Constraints:**
- 1 ≤ `i` ≤ `n - 1`

**Example 1:**
> **Input:** n = 7, latency = [3, 1, 2, 1, 5, 4] 
> **Output:** 3 
> **Explanation:** We can increment the latencies as follows:
>    - Incrementing edge latency[0] by 1. (Connecting nodes 0 and 1)
>    - Incrementing edge latency[3] by 1. (Connecting nodes 1 and 4)
>    - Incrementing edge latency[5] by 1. (Connecting nodes 2 and 6)  
> 
> After making the above increments, the cost from the node to each leaf node is equal to 6, which is the minimal result we can achieve.
>
> Before: 
><img src="https://res.cloudinary.com/algro/image/upload/v1745889731/production/post/6810271f2590daeb41a329e5/vqm8em3qcabiqzd7ol1b.png" alt="" height="200" width="250" />
>After: 
<img src="https://res.cloudinary.com/algro/image/upload/v1745889777/production/post/6810271f2590daeb41a329e5/l0kujzcb5wezkihs4po1.png" alt="" height="200" width="250" />  

**Example 2:**
> **Input:** n = 1, latency = []
**Output:** 0  

**Example 3:**
> **Input:** n = 6, latency = [3, 2, 1, 4, 5, 0]
**Output:** 8

## Signature

```java
public int minAdditionalLatency(int n, int[] latency)
```

## Test cases

**Case 1**

```
Input:    n = 7
Input:    latency = [3, 1, 2, 1, 5, 4]
Expected: 3
```

**Case 2**

```
Input:    n = 1
Input:    latency = []
Expected: 0
```

**Case 3**

```
Input:    n = 6
Input:    latency = [3, 2, 1, 4, 5, 0]
Expected: 8
```

**Case 4**

```
Input:    n = 3
Input:    latency = [2, 2]
Expected: 0
```

**Case 5**

```
Input:    n = 7
Input:    latency = [1, 2, 4, 1, 1, 1]
Expected: 5
```

**Case 6**

```
Input:    n = 7
Input:    latency = [1, 1, 1, 1, 1, 1]
Expected: 0
```
