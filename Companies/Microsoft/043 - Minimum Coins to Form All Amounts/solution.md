# Minimum Coins to Form All Amounts

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | GREEDY, BINARY_SEARCH |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67803a256fee41e51af73ddb/practice?questionId=67803efe6fee41e51af73ddc |

## Problem

You are given an array of coin denominations and an integer `max`, and you are asked to form every integer amount from 1 up to `max` using these coins.

Find the **minimal** number of coins used while still being able to create every value in the range `[1, max]`. Return `-1` if these coin denominations cannot form any amount in that range.

**Constraints:**
- `$$1 \leq \text{max} \leq 10^5$$`.
- Coin denominations are positive integers.

**Example 1:**

>  **Input:** coins = [1, 2, 5], max = 11
> **Output:** 5
> **Explanation:** With a total of 5 coins (at least 1 $1 coin, 2 $2 coins, and 2 $5 coins), we can cover all amounts from 1 to 11.
> - $1: 1 * $1
> - $2: 1 * $2
> - $3: 1 * $1 + 1 * $2
> - $4: 2 * $2
> - $5: 1 * $1 + 2 * $2
> - $6: 1 * $5 + 1 * $1
> - $7: 1 * $5 + 1 * $2
> - $8: 1 * $1 + 1 * $2 + 1 * $5
> - $9: 1 * $5 + 2 * $2
> - $10: 2 * $5
> - $11: 2 * $5 + 1 * $1
>
> Across all these amounts, we only need 5 coins in total.

**Example 2:**
> **Input:** coins = [1, 3, 4], max = 6
**Output:** 4

**Example 3:**
> **Input:** coins = [2, 5], max = 10
**Output:** -1

## 推荐算法

**贪心扩展连续可凑金额，用二分选最大的无缺口面额**

按示例，每种面额可重复选，选出的同一批硬币要能分别凑出每个目标。若已能凑出 0 到 s，加一枚面额 v 就能再凑出 v 到 s + v。要接上原区间，v 至多为 s + 1。每次取允许的最大值，相同枚数下能覆盖的上界就最大。

面额数为 n，最终选了 k 枚。排序和二分共需 O((n + k) log(n + 1)) 时间，除排序外额外空间 O(1)，Java 排序最坏可用 O(n) 辅助空间。

## 伪代码

```text
若面额表为空或目标上限小于 1，返回 -1
按面额升序排序，最小值不是 1 就无法覆盖金额 1，返回 -1
从可凑上界 s = 0、硬币数为 0 开始
只要 s 还小于目标上限
    二分找最后一个不大于 s + 1 的面额，选取一枚
    将这个面额加到 s 上，硬币数加一，不从面额表删除它
返回累计的硬币数
```

## Solution

```java
import java.util.*;

class Solution {
    public int findMinimalCoins(int[] coins, int max) {
        if (coins == null || coins.length == 0 || max < 1) {
            return -1;
        }

        Arrays.sort(coins);
        if (coins[0] != 1) {
            return -1;
        }

        // Greedy coverage
        int covered = 0;
        int totalCoins = 0;
        while (covered < max) {
            int need = covered + 1;
            int val = largestCoinAtMost(coins, need);
            covered += val;
            totalCoins++;
        }
        return totalCoins;
    }

    private int largestCoinAtMost(int[] coins, int target) {
        int lo = 0, hi = coins.length - 1;
        int ans = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (coins[mid] <= target) {
                ans = coins[mid];
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return ans;
    }
}
```

## Signature

```java
public int findMinimalCoins(int[] coins, int max)
```

## Test cases

**Case 1**

```
Input:    coins = [1, 2, 5]
Input:    max = 11
Expected: 5
```

**Case 2**

```
Input:    coins = [1, 3, 4]
Input:    max = 6
Expected: 4
```

**Case 3**

```
Input:    coins = [2, 5]
Input:    max = 10
Expected: -1
```

**Case 4**

```
Input:    coins = [1, 2, 5, 10]
Input:    max = 27
Expected: 6
```

**Case 5**

```
Input:    coins = [1]
Input:    max = 1
Expected: 1
```

**Case 6**

```
Input:    coins = [1, 2, 4, 8, 16]
Input:    max = 63
Expected: 7
```

**Case 7**

```
Input:    coins = [1, 5, 10, 25]
Input:    max = 100
Expected: 10
```

**Case 8**

```
Input:    coins = [1, 3, 7]
Input:    max = 20
Expected: 6
```
