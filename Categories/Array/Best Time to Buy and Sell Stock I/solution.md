# Best Time to Buy and Sell Stock I

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

给个array of stock prices, 限制能交易(买/买)一轮, 问如何找到最大profit.

#### 理解意思是关键
- 每天都就交易价格，n天只让买卖一次，那就找个最低价买进，找个最高价卖出
- 记录每天最小值Min是多少. O(n)
- 每天都算和当下的Min买卖，profit最大多少.

## 推荐算法

**枚举唯一的卖出日，记录此前最低买价**

假设今天卖出，最好在今天之前价格最低时买入。先用旧的最低价算利润，再把今天的价格纳入最低价，就不会把卖出日选在买入日之前。允许不交易，所以一直下跌时答案为零。

时间 O(n)，额外空间 O(1)。先按 long 做差，再检查最大利润能否用 int 表示。

## 伪代码

```text
如果不足两天，返回 0
最低买价 ← 第一天的价格，最大利润 ← 0
从第二天开始逐日查看：
    用 今日价格 − 最低买价 更新最大利润
    如果今日价格更低，用它替换最低买价
返回最大利润
```

## Solution

```java
class Solution {
    public int maxProfit(int[] prices) {
        if (prices.length < 2) return 0;
        int lowest = prices[0];
        long best = 0;
        for (int i = 1; i < prices.length; i++) {
            best = Math.max(best, (long) prices[i] - lowest);
            lowest = Math.min(lowest, prices[i]);
        }
        return Math.toIntExact(best);
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) {
            return 0;
        }
        int profit = 0, min = prices[0];
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < min) {
                min = prices[i];
            } else {
                profit = Math.max(profit, prices[i] - min);
            }
        }
        return profit;
    }
}

 /*
 #### 理解意思是关键
- 每天都就交易价格，n天只让买卖一次，那就找个最低价买进，找个最高价卖出
- 记录每天最小值Min是多少. O(n)
- 每天都算和当下的Min买卖，profit最大多少.

#### DP
- Find min value for first i items, new dp[n + 1].
- dp[i]: 前i天, prices最小的price是多少: min cost of first i days
- 然后用当天的price做减法dp[i]算max profit.
- Time, Space: O(n)
- 更进一步, 用一个min来表示min[i], 因为计算中只需要当下的min.
 */
```
