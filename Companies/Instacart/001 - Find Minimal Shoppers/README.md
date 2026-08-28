# Find Minimal Shoppers 

| Field | Value |
| --- | --- |
| Company | Instacart |
| Difficulty | HARD |
| Topics | BINARY_SEARCH, HEAP |
| Interview stage | ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/instacart/coding-questions/688102f5f96758aa78e1d679/practice?questionId=688102fcf96758aa78e1d67a |

## Problem

*(This question is a variation of the LeetCode question [1701. Average Waiting Time](https://leetcode.com/problems/average-waiting-time/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A shopper's logistics company is managing customer orders and needs to maintain efficient service by controlling the average wait time for order fulfillment.

You are given an unsorted array `orders`, where each `orders[i] = [duration, arrivalTime]`:

* `duration` is the time required to complete the `$$i^{\text{th}}$$` customer's order.
* `arrivalTime` is the time at which the `$$i^{\text{th}}$$` customer places their order.

There are multiple shoppers, and each shopper can only process **one order at a time**. When a new order arrives at `arrivalTime`, it is assigned to any available shopper who can begin the order immediately. If all shoppers are busy, the order waits until the next shopper becomes available. All orders must be fulfilled in the order they arrive.

Besides, a customer's **waiting time** is defined as the time between their `arrivalTime` and when their order is completed, and the **average waiting time** is defined as the sum of all customers' waiting times divided by the total number of orders.

Given a floating-point number `k`, return the **minimum** number of shoppers required so that the average waiting time for all customers **does not** exceed `k`. If it is impossible to achieve this criterion, return `-1`.

**Constraints:**

* 1 ≤ `orders.length` ≤ `$$10^4$$`
* `orders[i].length` = 2
* 1 ≤ `duration`, `arrivalTime` ≤ `$$10^4$$`
* 0 ≤ `k` ≤ `$$10^4$$`

**Example 1:**

> **Input:** orders = \[[4, 1], \[5, 2], \[2, 3]], k = 5.0
> **Output:** 2
> **Explanation:**
> * With 1 shopper:
>   * Order 1: arrives at 1, processing begins at 1, finishes at 5. Wait time = 5 - 1 = 4
>   * Order 2: arrives at 2, but the shopper is occupied until 5, so processing starts at 5, finishes at 10. Wait time = 10 - 2 = 8
>   * Order 3: arrives at 3, but the shopper is busy until 10, so processing starts at 10, finishes at 12. Wait time = 12 - 3 = 9
>   * Average wait time = (4 + 8 + 9) / 3 = 7.0, which exceeds 5.0.
> * With 2 shoppers:
>
>   * Order 1: arrives at 1, assigned to shopper 1, so processing starts at 1, ends at 5. Wait time = 5 - 1 = 4
>   * Order 2: arrives at 2, and shopper 2 is available, so processing starts at 2, ends at 7. Wait time = 7 - 2 = 5
>   * Order 3: arrives at 3, both shoppers are busy (shopper 1 until 5, shopper 2 until 7). The next available shopper is ready at 5, so processing starts at 5, ends at 7. Wait time = 7 - 3 = 4
>   * Average wait time = (4 + 5 + 4) / 3 ≈ 4.33, which is less than 5.0.
> * Therefore, the minimum number of shoppers required is 2.

**Example 2:**

> **Input:** orders = \[[4, 1], \[4, 2], \[4, 3], \[4, 4]], k = 4.3
> **Output:** 3

**Example 3:**

> **Input:** orders = \[[10, 1], \[10, 2], \[10, 3], \[1, 4]], k = 2.0
> **Output:** -1

## Signature

```java
public int getMinShoppers(int[][] orders, double k)
```

## Test cases

**Case 1**

```
Input:    orders = [[4, 1], [5, 2], [2, 3]]
Input:    k = 5
Expected: 2
```

**Case 2**

```
Input:    orders = [[4, 2], [4, 1], [4, 4], [4, 3]]
Input:    k = 4.3
Expected: 3
```

**Case 3**

```
Input:    orders = [[10, 1], [10, 2], [10, 3], [1, 4]]
Input:    k = 2
Expected: -1
```

**Case 4**

```
Input:    orders = [[1, 1], [3, 2], [2, 3], [4, 4], [1, 5], [2, 6]]
Input:    k = 3
Expected: 2
```

**Case 5**

```
Input:    orders = [[5, 1], [5, 1], [5, 1], [5, 1], [5, 1], [2, 8], [2, 8]]
Input:    k = 5.2
Expected: 4
```

**Case 6**

```
Input:    orders = [[5, 1]]
Input:    k = 5
Expected: 1
```

**Case 7**

```
Input:    orders = []
Input:    k = 1
Expected: 0
```
