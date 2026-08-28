# Maximum Combination Health

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | HEAP |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/676efae4b2c9d428b406a286/practice?questionId=676efc4fb2c9d428b406a287 |

## Problem

A futuristic research facility is racing to develop cutting-edge artificial intelligence, "AURA", which requires a carefully balanced ecosystem of computing power. The facility has acquired a collection of `n` advanced servers, each with a unique **health rating** and belonging to a specific **model series**. The AI core, however, can only harmonize with a limited diversity of server models at once due to compatibility constraints.

To stabilize AURA's neural matrix, your engineering team must choose a subset of servers for installation. Your goal is to select servers of **at most** `k` different model series to **maximize** the combined health rating of all active servers. Note that every server's health rating contributes to the system's reliability, but introducing too many models will destabilize AURA's learning algorithms.

Given two integer arrays `health` and `serverType`, and an integer `k`, return the maximum possible sum of health ratings for any group of servers using **no more than k distinct model series**.

**Constraints:**
- 1 <= `k` <= `n` <= `$$10^3$$`
- 1 <= `health[i]` <= `$$10^5$$`
- 1 <= `serverType[i]` <= `n`

**Example 1:**
> **Input:** health = [1, 3, 1, 5, 3, 2, 4], serverType = [1, 2, 1, 3, 1, 4, 5], k = 3 
> **Output:** 14
> **Explanation:** 
> - Type 1 total health: 1 + 1 + 3 = 5.
> - Type 2 total health: 3.
> - Type 3 total health: 5.
> - Type 4 total health: 2.
> - Type 5 total health: 4.  
>
>  With k = 3, selecting type 1, type 3, and type 5 yields the maximum health sum of 5 + 5 + 4 = 14.

**Example 2:**
> **Input:** health = [1, 2, 3, 10, 10], serverType = [3, 3, 1, 2, 5], k = 2
**Output:** 20

**Example 3:**
> **Input:** health = [4, 5, 5, 6], serverType = [1, 2, 1, 2], k = 1
**Output:** 11

## Signature

```java
public int getMaximumSum(int[] health, int[] serverType, int k)
```

## Test cases

**Case 1**

```
Input:    health = [1, 3, 1, 5, 3, 2, 4]
Input:    serverType = [1, 2, 1, 3, 1, 4, 5]
Input:    k = 3
Expected: 14
```

**Case 2**

```
Input:    health = [1, 2, 3, 10, 10]
Input:    serverType = [3, 3, 1, 2, 5]
Input:    k = 2
Expected: 20
```

**Case 3**

```
Input:    health = [4, 5, 5, 6]
Input:    serverType = [1, 2, 1, 2]
Input:    k = 1
Expected: 11
```

**Case 4**

```
Input:    health = [7, 8, 9, 10, 11]
Input:    serverType = [1, 1, 2, 2, 3]
Input:    k = 3
Expected: 45
```

**Case 5**

```
Input:    health = [5, 15, 10, 20, 25]
Input:    serverType = [1, 2, 1, 3, 3]
Input:    k = 2
Expected: 60
```
