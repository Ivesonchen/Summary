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

## 推荐算法

**二分人手数量，用最小堆模拟订单完成时间**

等待时间算到订单完成，连处理本身的耗时都不能省。按到达时间处理，同一时刻按 Java 约定先处理短单。固定这个次序后，多一个人不会让任何订单更晚开始，因而可以二分找第一个平均耗时达标的人数。

有 n 份订单。排序时间 O(n log n)，试算 p 人用 O(n log(p + 1)) 时间，总时间 O(n log²(n + 1))，排序及堆的空间 O(n)。

## 伪代码

```text
没有订单返回 0，若平均处理时长已经超过 k，返回 -1
将订单按到达时间升序排列，同时到达的按处理时长升序排列
在人手 1 到 n 之间二分，每次用空的最小堆试算中间人数
    逐单移除在本单到达时或之前已完成的记录
    若人手已满，取出最早完成时刻作为空闲时间，否则可以立即开始
    在不早于到达时刻的前提下开工，加上处理时长，把完成时刻放回堆
    累加每单的完成时刻减到达时刻，再除以订单数
    若平均值不超过 k 就下调人数上界，否则把下界移到试算人数之后
返回上下界相遇时的人数
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int getMinShoppers(int[][] orders, double k) {
        if (orders.length == 0) {
            return 0;
        }

        int totalDuration = 0;
        for (int[] order : orders) {
            totalDuration += order[0];
        }
        if (((double) totalDuration) / orders.length > k) {
            return -1;
        }

        // Sort orders by the time they are received, if received time is the same, we want short order be processed first
        Arrays.sort(orders, (a, b) -> {
            if (a[1] == b[1]) {
                return a[0] - b[0];
            } else {
                return a[1] - b[1];
            }
        });

        // Binary search to find the minimum number of shoppers
        int lo = 1, hi = orders.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            double avgTime = getAverageWaitTime(orders, mid);
            if (avgTime <= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }

    private double getAverageWaitTime(int[][] orders, int shoppers) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(); // min heap to store the end time of each shopper
        int totalWait = 0, start = orders[0][1];

        for (int i = 0; i < orders.length; i++) {
            int duration = orders[i][0];
            int arrive = orders[i][1];

            while (!pq.isEmpty() && pq.peek() <= arrive) {
                pq.poll();
            }

            if (pq.size() == shoppers) {
                start = pq.poll(); // Poll the earliest finished order, then we can start proceed the next order immediately
            }

            // If we have finished all the orders, we can start the next order immediately
            start = Math.max(start, arrive);

            int finished = start + duration;
            pq.offer(finished);
            totalWait += (finished - arrive);
        }

        return ((double) totalWait) / orders.length;
    }
}
```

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
