# Target Stock Portfolio Operations

| Field | Value |
| --- | --- |
| Company | Optiver |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/optiver/coding-questions/6961f1ea8742114304441d26/practice?questionId=6961f1ef8742114304441d28 |

## Problem

You are given three integers: `initial`, `target`, and `m`. You currently hold `initial` shares of a stock. In one operation, you can either **buy** one share (increase your holdings by `1`) or **sell** one share (decrease your holdings by `1`).

You may perform **at most** `m` operations in total. At no point can your holdings become negative. In other words, you cannot sell if you have `0` shares.

Return the number of **distinct** operation sequences that end with exactly `target` shares after **at most** `m` operations.

**Constraints:**
- 0 ≤ `initial`, `target` ≤ 1000
- 0 ≤ `m` ≤ 100

**Example 1:**
> **Input:** initial = 1, target = 2, m = 3
> **Output:** 4
> **Explanation:** The valid operation sequences are:
>
> 1. Buy: 1 → 2
> 2. Buy, Buy, Sell: 1 → 2 → 3 → 2
> 3. Buy, Sell, Buy: 1 → 2 → 1 → 2
> 4. Sell, Buy, Buy: 1 → 0 → 1 → 2
>
> In each sequence, the number of shares never drops below 0, and each sequence uses at most 3 operations. All sequences end at 2 shares.

**Example 2:**
> **Input:** initial = 0, target = 1, m = 1
> **Output:** 1

**Example 3:**
> **Input:** initial = 2, target = 4, m = 6
> **Output:** 20

## 推荐算法

**按操作数分层统计到达各持股量的方案，再累加各层的目标数**

同样持股量下，下一步能做什么与之前的买卖顺序无关，因此可把不同路径的条数相加。每一层只表示恰好走这么多步，题目允许至多 m 步，还要计入零步到达的情况。100 步的方案数可能连 long 也放不下。

设 H=initial+m+1。按题内至多 100 步计，时间 O((m+1)H)，滚动数组空间 O(H)。若计大整数位运算，单个计数最多 O(m+1) 位。

## 伪代码

```text
若初始持股量与目标的差的绝对值超过 m，返回 0
初始层只在起始持股量处记 1 条路径，把这层目标处的值计入总数
每多做一步就清空下一层，最多做 m 轮
    对当前每个有路径的持股量，将路径数加到多一股的格子，不超过初始量加 m
    只有持股量大于 0 时，才把同一批路径数加到少一股的格子
    换到下一层，将该层到达目标的条数加到总数
精确方法返回大整数总数，原 int 接口在超出范围时抛出算术异常
```

## Solution

```java
import java.math.BigInteger;
import java.util.*;

class Solution {
    public int countTargetSequences(int initial, int target, int m) {
        return countTargetSequencesExact(initial, target, m).intValueExact();
    }

    public BigInteger countTargetSequencesExact(int initial, int target, int m) {
        if (Math.abs(initial - target) > m) return BigInteger.ZERO;
        int limit = initial + m;
        BigInteger[] ways = new BigInteger[limit + 1];
        Arrays.fill(ways, BigInteger.ZERO);
        ways[initial] = BigInteger.ONE;
        BigInteger total = ways[target];
        for (int step = 1; step <= m; step++) {
            BigInteger[] next = new BigInteger[limit + 1];
            Arrays.fill(next, BigInteger.ZERO);
            for (int shares = 0; shares <= limit; shares++) {
                BigInteger count = ways[shares];
                if (count.signum() == 0) continue;
                if (shares < limit) next[shares + 1] = next[shares + 1].add(count);
                if (shares > 0) next[shares - 1] = next[shares - 1].add(count);
            }
            ways = next;
            total = total.add(ways[target]);
        }
        return total;
    }
}
```

## Signature

```java
public int countTargetSequences(int initial, int target, int m)
```

## Test cases

**Case 1**

```
Input:    initial = 1
Input:    target = 2
Input:    m = 3
Expected: 4
```

**Case 2**

```
Input:    initial = 0
Input:    target = 1
Input:    m = 1
Expected: 1
```

**Case 3**

```
Input:    initial = 2
Input:    target = 4
Input:    m = 6
Expected: 20
```

**Case 4**

```
Input:    initial = 3
Input:    target = 0
Input:    m = 7
Expected: 19
```

**Case 5**

```
Input:    initial = 10
Input:    target = 15
Input:    m = 20
Expected: 66691
```

**Case 6**

```
Input:    initial = 5
Input:    target = 5
Input:    m = 0
Expected: 1
```

**Case 7**

```
Input:    initial = 2
Input:    target = 5
Input:    m = 2
Expected: 0
```
