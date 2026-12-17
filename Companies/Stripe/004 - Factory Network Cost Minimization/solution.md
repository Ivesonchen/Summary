# Factory Network Cost Minimization

| Field | Value |
| --- | --- |
| Company | Stripe |
| Difficulty | HARD |
| Topics | DEPTH_FIRST_SEARCH, MEMOIZATION |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/stripe/coding-questions/6a1a10d2c81f779dc6a23793/practice?questionId=6a1a10e2c81f779dc6a23794 |

## Problem

A manufacturing company is building `N` factories. Each factory must choose exactly one of its available build options, and each option has an associated build cost. Different factories may have different numbers of options.

Given `costs`, a 2D list where `costs[i][j]` is the build cost for factory `i`'s `$$j^{\text{th}}$$` option, return the **minimum** total build cost. The total build cost is the sum of the chosen build costs across all factories.

**Constraints:**
- 1 ≤ `N` ≤ 100
- 1 ≤ `cost[i].length` ≤ 100
- 1 ≤ `costs[i][j]` ≤ `$$10^6$$`

**Example 1:**
> **Input:** costs = [[10, 20, 35], [35, 50, 25], [30, 5, 40]]
> **Output:** 40
> **Explanation:** Factory 0 picks the option with cost 10, factory 1 picks cost 25, and factory 2 picks cost 5. The total is 10 + 25 + 5 = 40.

**Example 2:**
> **Input:** costs = [[100, 50, 30, 8], [200, 150, 75, 12], [90, 60, 25, 3], [400, 300, 100, 20]]
> **Output:** 43

**Example 3:**
> **Input:** costs = [[5, 3, 8, 1, 9], [10, 7], [100, 50, 25, 12, 6, 3], [4]]
> **Output:** 15

## 推荐算法

**逐厂取最低报价再求和**

每家工厂必须选一个方案，工厂之间没有联动条件。任一方案若不是本厂最低价，换成最低价都不会增加总成本。因此逐行最小值之和既是下界，也是可实现的总价。

所有工厂共提供 k 个选项。时间 O(k)，额外空间 O(1)。

## 伪代码

```text
总成本从 0 开始
逐行查看每家工厂的备选费用
    将本厂最低价重置为最大整数
    扫过本行全部报价，每次保留较小值
    只在本行结束后把最低价加到总成本
返回总成本
```

## Solution

```java
import java.util.Arrays;
import java.util.List;

class Solution {
    public int minBuildCost(List<List<Integer>> costs) {
        int total = 0;
        for (List<Integer> options : costs) {
            int min = Integer.MAX_VALUE;
            for (int cost : options) {
                min = Math.min(min, cost);
            }
            total += min;
        }

        return total;
    }
}
```

## Signature

```java
public int minBuildCost(List<List<Integer>> costs)
```

## Test cases

**Case 1**

```
Input:    costs = [[10, 20, 35], [35, 50, 25], [30, 5, 40]]
Expected: 40
```

**Case 2**

```
Input:    costs = [[100, 50, 30, 8], [200, 150, 75, 12], [90, 60, 25, 3], [400, 300, 100, 20]]
Expected: 43
```

**Case 3**

```
Input:    costs = [[5, 3, 8, 1, 9], [10, 7], [100, 50, 25, 12, 6, 3], [4]]
Expected: 15
```

**Case 4**

```
Input:    costs = [[4, 2, 6], [3, 8, 1]]
Expected: 3
```

**Case 5**

```
Input:    costs = [[7]]
Expected: 7
```
