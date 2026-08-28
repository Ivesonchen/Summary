# Maximum Throughput

| Field | Value |
| --- | --- |
| Company | Snowflake |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/snowflake/coding-questions/69bef37921f6ab4226963c4a/practice?questionId=69bef61921f6ab4226963c5a |

## Problem

A company wants to increase the throughput of a message-processing pipeline while staying within a fixed scaling budget.

You are given two integer arrays `throughput` and `scalingCost`, both of length `n`. Service `i` starts with throughput `throughput[i]`, and one upgrade for that service costs `scalingCost[i]`.

The services form a pipeline, so each message must pass through every service in order. As a result, the throughput of the whole pipeline is the **minimum** throughput among all services after scaling.

Each service may be upgraded any number of times. If service `i` is upgraded `x` times, its throughput becomes `throughput[i] * (1 + x)`, and the total cost for that service becomes `x * scalingCost[i]`.

Return the **maximum** possible pipeline throughput that can be achieved without spending more than `budget`.

**Constraints:**
- `throughput.length` = `scalingCost.length` = `n`  ≥ 1
- `budget` ≥ 0

**Example 1:**
> **Input:** throughput = [4, 2, 7], scalingCost = [3, 5, 6], budget = 32
> **Output:** 10
> **Explanation:** In this example, you can upgrade service 0 two times (4 × 3 = 12; cost 6), service 1 four times (2 × 5 = 10; cost 20), and service 2 one time (7 × 2 = 14; cost 6), for a total cost of 32, which exactly uses the entire budget. After these upgrades, the throughputs are [12, 10, 14]. The pipeline throughput is determined by the lowest among these values, which is 10. No higher minimum throughput is possible without exceeding the budget.

**Example 2:**
> **Input:** throughput = [5], scalingCost = [4], budget = 8
> **Output:** 15

**Example 3:**
> **Input:** throughput = [3, 6, 9], scalingCost = [2, 100, 100], budget = 4
> **Output:** 6

## Signature

```java
public int maximumThroughput(List<Integer> throughput, List<Integer> scalingCost, int budget)
```

## Test cases

**Case 1**

```
Input:    throughput = [4, 2, 7]
Input:    scalingCost = [3, 5, 6]
Input:    budget = 32
Expected: 10
```

**Case 2**

```
Input:    throughput = [5]
Input:    scalingCost = [4]
Input:    budget = 8
Expected: 15
```

**Case 3**

```
Input:    throughput = [3, 6, 9]
Input:    scalingCost = [2, 100, 100]
Input:    budget = 4
Expected: 6
```

**Case 4**

```
Input:    throughput = [10, 1, 10]
Input:    scalingCost = [100, 1, 100]
Input:    budget = 9
Expected: 10
```

**Case 5**

```
Input:    throughput = [8, 8, 8]
Input:    scalingCost = [5, 6, 7]
Input:    budget = 0
Expected: 8
```

**Case 6**

```
Input:    throughput = [2, 5]
Input:    scalingCost = [3, 4]
Input:    budget = 2
Expected: 2
```

**Case 7**

```
Input:    throughput = [1, 2, 3]
Input:    scalingCost = [1, 10, 10]
Input:    budget = 20
Expected: 3
```
