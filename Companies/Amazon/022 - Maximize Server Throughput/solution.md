# Maximize Server Throughput

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | EASY |
| Topics | ARRAY, GREEDY |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67d897571989183df5382510/practice?questionId=67d8a1d71989183df538251a |

## Problem

You are given an array `hostThroughput` with `N` elements, where each element represents the throughput of a host server. Your task is to form as many clusters as possible, with each cluster consisting of exactly **three** distinct servers.

The *throughput* of a cluster is defined as the **median** of the three throughput values. Note that each server can belong to at most one cluster, and any leftover servers will remain unused. The goal is to maximize the overall system throughput, which is the sum of the medians from all clusters.

**Constraints:**
- 1 ≤ `N` ≤ `$$10^5$$`
- 1 ≤ `hostThroughput[i]`≤ `$$10^9$$`

**Example 1:**

> **Input:** hostThroughput = [8, 6, 3, 4, 4, 5, 6]
> **Output:** 11
> **Explanation:** The maximum number of clusters that can be formed is 2, with one host server remaining unused.
One possible way to form the clusters is to select the `$$1^{\text{st}}$$`,`$$2^{\text{nd}}$$` and `$$3^{\text{rd}}$$` host servers for the first cluster, and the `$$4^{\text{th}}$$`, `$$6^{\text{th}}$$` and `$$7^{\text{st}}$$` host servers for the second.
>
> The throughput of the first cluster [8, 6, 3] is 6 (the median), and the throughput of the second cluster [4, 5, 6] is 5. Thus, the system throughput is 6 + 5 = 11.

**Example 2:**

> **Input:** hostThroughput = [9, 8, 7, 6, 5, 4]
> **Output:** 14

**Example 3:**

> **Input:** hostThroughput = [100, 1, 10, 5, 50, 20]
> **Output:** 60

## 推荐算法

**从最大端两两取数，把每对中较小的数作为中位数**

每个三人组要贡献一个较大的中位数，就必须同时消耗另一个不小于它的数。所以从大到小，第 i 大的中位数至多是第 2i 大的元素。用最小端的数补齐每组的第三个位置，就能同时达到这些上界。

排序时间 O(n log n)，额外空间 O(n) 用于副本。总和可能超过 int，完整结果由 maximumExact 返回。

## 伪代码

```text
最多能组出的组数 ← 总数整除 3
将吞吐量从小到大排序，准备一个长整数总和
从倒数第二个位置开始，每次把当前值作为一组的中位数计入
    向左跨两格，跳过为该组预留的较大值
    最小的一批数负责补位，不影响这部分求和
凑够规定组数后返回总和
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int maximizeServerThroughput(int[] hostThroughput) {
        return Math.toIntExact(maximumExact(hostThroughput));
    }

    public long maximumExact(int[] hostThroughput) {
        int[] sorted = hostThroughput.clone();
        Arrays.sort(sorted);
        long total = 0;
        int index = sorted.length - 2;
        for (int groups = sorted.length / 3; groups > 0; groups--) {
            total += sorted[index];
            index -= 2;
        }
        return total;
    }
}
```

## Signature

```java
public int maximizeServerThroughput(int[] hostThroughput)
```

## Test cases

**Case 1**

```
Input:    hostThroughput = [8, 6, 3, 4, 4, 5, 6]
Expected: 11
```

**Case 2**

```
Input:    hostThroughput = [9, 8, 7, 6, 5, 4]
Expected: 14
```

**Case 3**

```
Input:    hostThroughput = [100, 1, 10, 5, 50, 20]
Expected: 60
```

**Case 4**

```
Input:    hostThroughput = [7, 7, 7, 7, 7, 7]
Expected: 14
```

**Case 5**

```
Input:    hostThroughput = [10, 20, 30]
Expected: 20
```

**Case 6**

```
Input:    hostThroughput = [10, 9, 8, 7, 6, 5, 4, 3, 2]
Expected: 21
```

**Case 7**

```
Input:    hostThroughput = [1000000000, 500000000, 300000000, 200000000, 100000000, 50000000]
Expected: 700000000
```

**Case 8**

```
Input:    hostThroughput = [10, 20]
Expected: 0
```

**Case 9**

```
Input:    hostThroughput = [10, 20, 30, 40, 50, 60, 70]
Expected: 100
```
