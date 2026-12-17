# Shortest Hiking Distance

| Field | Value |
| --- | --- |
| Company | Pinterest |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH, GREEDY |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/pinterest/coding-questions/681aa0210a6e86cbf10c58f8/practice?questionId=681aa38c0a6e86cbf10c58f9 |

## Problem

You're planning a hike along a straight trail with a series of stops represented by a **non-decreasing** array `t` of length `n`, where `t[i]` indicates the distance from the starting point to the `$$i^{\text{th}}$$` stop.

The hike begins at `t[0] = 0` (the starting point) and ends at `t[n – 1]` (the destination). You may choose up to `k` intermediate stops to rest overnight. Each day, you travel from your previous stop (or the start) to the next chosen stop (or the destination), and the daily distance is calculated as the difference between those two stops.

Your goal is to select at most `k` rest stops so that the longest distance traveled in a single day is **minimized**.
Return the smallest possible value of this longest single-day distance.

**Constraints:**

* 0 ≤ `n` ≤ `$$10⁵$$`
* 0 ≤ `k` ≤ `$$10⁵$$`
* `$$0$$` ≤ `t[i]` ≤ `$$10⁹$$`

**Example 1:**

> **Input:** k = 1, t = [0, 4, 7, 11, 12]
> **Output:** 7
> **Explanation:** If you choose to stop at `t[2]`, your daily segments are 0 → 7 (distance 7) and 7 → 12 (distance 5), resulting in a maximum daily distance of 7, which is the smallest possible among other options. In contrast, stopping at `t[1]` yields 0 → 4 (distance 4) and 4 → 12 (distance 8), with a higher maximum of 8.

**Example 2:**

> **Input:** k = 5, t = \[0, 5, 10]
> **Output:** 5

**Example 3:**

> **Input:** k = 4, t = \[0, 2, 8, 10]
> **Output:** 6

## 推荐算法

**二分单日距离上限，按最远可达站贪心安排过夜**

单日上限越大，原本可行的路线仍然可行。固定上限后，走到最远可达站再过夜不会比提前停下需要更多次休息。若相邻站之间都跨不过去，再多休息也无用。题面允许空数组，按没有行程处理。

设站数为 n，总路程为 D。每次判定扫描一遍，时间 O(1+n log(D+2))，额外空间 O(1)。

## 伪代码

```text
不足两个站点就返回 0，候选上限从 0 到全程距离
当候选区间未缩成一点，取中间值作为每天最多能走的距离
    从首站出发，按序查看后续站点，过夜次数清零
    若当天走不到当前站，就在前一站过夜，更新出发位置并计一次休息
        若相邻站距离仍超过上限，或过夜次数超过 k，判定不可行
    若能到达终点，将右界收至中间值；否则将左界移到中间值加 1
返回两端相遇的最小可行上限
```

## Solution

```java
class Solution {
    public int minLongestDailyHike(int k, int[] t) {
        if (t.length < 2) return 0;
        int left = 0, right = t[t.length - 1] - t[0];
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (canCompleteWithMaxDistance(mid, k, t)) right = mid;
            else left = mid + 1;
        }
        return left;
    }

    private boolean canCompleteWithMaxDistance(int distance, int k, int[] t) {
        int stops = 0, start = t[0];
        for (int i = 1; i < t.length; i++) {
            if (t[i] - start <= distance) continue;
            start = t[i - 1];
            stops++;
            if (stops > k || t[i] - start > distance) return false;
        }
        return true;
    }
}
```

## Signature

```java
public int minLongestDailyHike(int k, int[] t)
```

## Test cases

**Case 1**

```
Input:    k = 1
Input:    t = [0, 4, 7, 11, 12]
Expected: 7
```

**Case 2**

```
Input:    k = 5
Input:    t = [0, 5, 10]
Expected: 5
```

**Case 3**

```
Input:    k = 4
Input:    t = [0, 2, 8, 10]
Expected: 6
```

**Case 4**

```
Input:    k = 2
Input:    t = [0, 1, 10, 20, 25, 50]
Expected: 25
```

**Case 5**

```
Input:    k = 3
Input:    t = [0, 100, 200, 201, 202, 300]
Expected: 100
```
