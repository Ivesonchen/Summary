# Count of Stable Subarrays

| Field | Value |
| --- | --- |
| Company | Scaleai |
| Difficulty | MEDIUM |
| Topics | PREFIX_SUM |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/scaleai/coding-questions/68f561de577eec16d6b9c926/practice?questionId=68f82cd8d7ff180d0ab950c7 |

## Problem

A data center operates a series of servers arranged in a line, each with a specific processing capacity. Engineers need to identify "stable" segments of consecutive servers for load balancing and maintenance planning.

You are given an array of integers `capacity` representing the capacity of `n` servers in a line. A contiguous subarray (or subsegment) of servers, from index `l` to `r`, is defined as **stable** if it satisfies two conditions:

1. Its length is **3 or more** servers.
2. The capacity of each **endpoint** server (at positions `l` and `r`) is equal to the sum of the capacities of all the **interior** servers (between positions `l` and `r`, exclusive). Formally, `capacity[l] == capacity[r] == sum(capacity[i])` for all `l < i < r`.

Your task is to find the total number of stable subsegments in the given array.

**Constraints:**
- 1 ≤ `capacity.length` ≤ 10<sup>5</sup>
- -10<sup>9</sup> ≤ `capacity[i]` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** capacity = [3, 1, 2, 3, 1, 2, 3]
> **Output:** 2
> **Explanation:** The subarray [3, 1, 2, 3] from index 0 to 3 and from index 3 to 6 appears twice and is stable, because capacity[0] == capacity[3] == 3, and the sum of interior elements (1 + 2) equals 3. Therefore, the final output is 2.

**Example 2:**
> **Input:** capacity = [2, 1, 1, 2]
> **Output:** 1

**Example 3:**
> **Input:** capacity = [1, 2, 3, 4, 5]
> **Output:** 0

## Signature

```java
public int countStableSubarrays(List<Integer> capacity)
```

## Test cases

**Case 1**

```
Input:    capacity = [3, 1, 2, 3, 1, 2, 3]
Expected: 2
```

**Case 2**

```
Input:    capacity = [2, 1, 1, 2]
Expected: 1
```

**Case 3**

```
Input:    capacity = [1, 2, 3, 4, 5]
Expected: 0
```

**Case 4**

```
Input:    capacity = [0, 0, 0, 0]
Expected: 3
```

**Case 5**

```
Input:    capacity = [5, 2, 3, 5, 2, 3, 5]
Expected: 2
```

**Case 6**

```
Input:    capacity = [1, 1]
Expected: 0
```

**Case 7**

```
Input:    capacity = [-3, -1, -2, -3, 5, -4, 1, 5]
Expected: 1
```

**Case 8**

```
Input:    capacity = [1, 2, 3, 10, 5, 5, 10, 4]
Expected: 1
```

**Case 9**

```
Input:    capacity = [9, 3, 3, 3, 9]
Expected: 2
```
