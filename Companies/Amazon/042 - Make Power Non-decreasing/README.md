# Make Power Non-decreasing

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/678738d8e20f8f324213c299/practice?questionId=67873a44e20f8f324213c29a |

## Problem

A cloud provider uses *n* servers to run a scalable application. We need the servers’ computational powers to be arranged in non-decreasing order. To achieve this, we can repeatedly pick any **contiguous** range of servers and increase each one’s power by some amount *x*. The goal is to make their powers non-decreasing while minimizing the total sum of all *x* values used. Return the minimal sum of increased power for all servers.

**Constraints:**

-  1 ≤ n ≤ `$$10^5$$`
- 1 ≤ `power[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** power = [3, 4, 1, 6, 2] 
> **Output:** 7
> **Explanation:** Add 3 units to the subarray from Index 2 to Index 4 and 4 units to the subarray from Index 4 to Index 4. The final computational power arrangement becomes [3, 4, 4, 9, 9]. The sum is 3 + 4 = 7.

**Example 2:**
> **Input:** power = [1, 2, 3] 
> **Output:** 0
> **Explanation:** The array is already non-decreasing, so no increments are needed.

**Example 3:**
> **Input:** power = [5, 3, 3, 2] 
> **Output:** 3

## Signature

```java
public int makePowerNonDecreasing(int[] power)
```

## Test cases

**Case 1**

```
Input:    power = [3, 4, 1, 6, 2]
Expected: 7
```

**Case 2**

```
Input:    power = [1, 2, 3]
Expected: 0
```

**Case 3**

```
Input:    power = [5, 3, 3, 2]
Expected: 3
```

**Case 4**

```
Input:    power = [1, 100, 1]
Expected: 99
```

**Case 5**

```
Input:    power = [3, 5, 2, 4, 6]
Expected: 3
```

**Case 6**

```
Input:    power = [10, 9, 8, 7]
Expected: 3
```

**Case 7**

```
Input:    power = [3, 5, 2, 6, 1]
Expected: 8
```
