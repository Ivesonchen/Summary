# Minimum Coin Combination Counts

| Field | Value |
| --- | --- |
| Company | Datadog |
| Difficulty | MEDIUM |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/datadog/coding-questions/69646161b481f959f9e384ec/practice?questionId=69646297b481f959f9e384ee |

## Problem

*(This question is a variation of the LeetCode question [322. Coin Change](https://leetcode.com/problems/coin-change/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an array coins containing **distinct** positive integers, where each element represents the denomination of a coin type. You also have an integer target, representing the desired amount to assemble. There is an **unlimited supply** of each coin type.

Return an array `counts` of length equal to the provided `coins` array, where `counts[i]` is the number of coins of denomination `coins[i]` used in a solution that forms the target using the **minimum** total number of coins.

If it is impossible to form a target using the given coin denominations, return an empty array.

**Constraints:**

* 1 ≤ `coins.length` ≤ 12
* 1 ≤ `coins[i]` ≤ 10⁴
* 0 ≤ `target` ≤ 10⁶
* All values in coins are distinct.

**Example 1:**

> **Input:** coins = [1, 2, 5], target = 11
> **Output:** [1, 0, 2]
> **Explanation:** You can use two $5 coins and one $1 coin to form $11.

**Example 2:**

> **Input:** coins = [2], target = 3
> **Output:** []

**Example 3:**

> **Input:** coins = [1], target = 0
> **Output:** [0]

## 推荐算法

**按金额求最少硬币数，记录最后一枚硬币再倒推**

从最优方案拿走最后一枚硬币，剩下的一定也是对应金额的最优方案。按金额从小到大填表，每个金额都可再次尝试所有面值。只在枚数严格变少时改记录，平局沿用先遇到的面值。

设面值数为 m、目标为 T。填表和回溯的时间 O(m(T + 1))，记录表和答案共占 O(T + m) 空间。

## 伪代码

```text
目标为零就按面值数返回一列零
金额 0 的最少枚数设为 0，其余设为 T + 1，表示不可达
从金额 1 到 T，按输入顺序尝试每个不大于当前金额的面值
    若减去该面值后的最少枚数加一更小，更新最少枚数并登记该面值的下标
若 T 仍不可达，返回空列表
否则从金额 T 倒推到 0，每次按登记下标给对应计数加一，再减去该面值
按原面值顺序返回计数列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> minCoinCounts(List<Integer> coins, int target) {
        if (target == 0) {
            List<Integer> result = new ArrayList<>();
            for (int i = 0; i < coins.size(); i++) {
                result.add(0);
            }
            return result;
        }

        int maxVal = target + 1;
        int[] dp = new int[target + 1];
        int[] prev = new int[target + 1];

        Arrays.fill(dp, maxVal);
        Arrays.fill(prev, -1);

        dp[0] = 0;

        for (int amt = 1; amt <= target; amt++) {
            for (int idx = 0; idx < coins.size(); idx++) {
                int coin = coins.get(idx);
                if (amt >= coin) {
                    int prevAmt = amt - coin;
                    if (dp[prevAmt] + 1 < dp[amt]) {
                        dp[amt] = dp[prevAmt] + 1;
                        prev[amt] = idx;
                    }
                }
            }
        }

        if (dp[target] == maxVal) {
            return new ArrayList<>();
        }

        List<Integer> counts = new ArrayList<>();
        for (int i = 0; i < coins.size(); i++) {
            counts.add(0);
        }

        int cur = target;
        while (cur > 0) {
            int idx = prev[cur];
            counts.set(idx, counts.get(idx) + 1);
            cur = cur - coins.get(idx);
        }

        return counts;
    }
}
```

## Signature

```java
public List<Integer> minCoinCounts(List<Integer> coins, int target)
```

## Test cases

**Case 1**

```
Input:    coins = [1, 2, 5]
Input:    target = 11
Expected: [1, 0, 2]
```

**Case 2**

```
Input:    coins = [2]
Input:    target = 3
Expected: []
```

**Case 3**

```
Input:    coins = [1]
Input:    target = 0
Expected: [0]
```

**Case 4**

```
Input:    coins = [5, 1, 2]
Input:    target = 11
Expected: [2, 1, 0]
```

**Case 5**

```
Input:    coins = [1, 3, 4]
Input:    target = 100
Expected: [0, 0, 25]
```

**Case 6**

```
Input:    coins = [7]
Input:    target = 14
Expected: [2]
```

**Case 7**

```
Input:    coins = [6, 10, 15]
Input:    target = 7
Expected: []
```
