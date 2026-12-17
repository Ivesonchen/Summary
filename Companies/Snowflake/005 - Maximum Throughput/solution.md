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

## 推荐算法

**二分整条流水线的目标吞吐量，逐服务核算最少升级费**

流水线达到 T 必须让每项服务都达到 T。基础吞吐量为 a 时，最少升级次数是 max(0,⌈T/a⌉−1)，各项费用相加就是最低预算。目标越高，最低预算不会变少。按吞吐量和费用非负理解，零基础无法提升，正基础且免费则不限制目标。

设有 n 项服务，U 为把全部预算分别投给单项付费服务所得上界的最小值。按数组索引计，时间 O(n log(U+2))，额外空间 O(1)。

## 伪代码

```text
若有基础吞吐量为 0 的服务，返回 0
用每项付费服务的「基础量 × (1 + 预算整除单价)」取最小上界 U，全免费且均可提升时报告无有限上界
在 0 到 U 间二分最大的可行目标 T
    对基础量 a 小于 T 的付费服务，至少要升级 (T−1) 整除 a 次
    若剩余预算买不起这些次数，判为不可行，否则扣费继续
    所有服务都达标就保留 T 并尝试更高目标，否则降低上界
返回最大可行吞吐量，完整长整数结果由 maximumThroughputLong 提供，原入口检查后转成 int
```

## Solution

```java
import java.util.List;

class Solution {
    public int maximumThroughput(List<Integer> throughput, List<Integer> scalingCost, int budget) {
        return Math.toIntExact(maximumThroughputLong(throughput, scalingCost, budget));
    }

    public long maximumThroughputLong(List<Integer> throughput, List<Integer> scalingCost, int budget) {
        long upper = Long.MAX_VALUE;
        for (int i = 0; i < throughput.size(); i++) {
            long base = throughput.get(i);
            long cost = scalingCost.get(i);
            if (base == 0) {
                return 0;
            }
            if (cost > 0) {
                upper = Math.min(upper, base * (1L + budget / cost));
            }
        }
        if (upper == Long.MAX_VALUE) {
            throw new ArithmeticException("No finite throughput limit");
        }
        long low = 0;
        while (low < upper) {
            long target = low + (upper - low + 1) / 2;
            if (canReach(target, throughput, scalingCost, budget)) {
                low = target;
            } else {
                upper = target - 1;
            }
        }
        return low;
    }

    private boolean canReach(long target, List<Integer> throughput,
                             List<Integer> scalingCost, long remaining) {
        for (int i = 0; i < throughput.size(); i++) {
            long base = throughput.get(i), cost = scalingCost.get(i);
            if (base >= target || cost == 0) {
                continue;
            }
            long times = (target - 1) / base;
            if (times > remaining / cost) {
                return false;
            }
            remaining -= times * cost;
        }
        return true;
    }
}
```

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
