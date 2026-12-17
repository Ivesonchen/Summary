# Best Time to Buy and Sell Stock with Cooldown

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 1 - Basic |

## Problem

Say you have an array for which the ith element is the price of a given stock on day i.

Design an algorithm to find the maximum profit. You may complete as many transactions as you like (ie, buy one and sell one share of the stock multiple times) with the following restrictions:

You may not engage in multiple transactions at the same time (ie, you must sell the stock before you buy again). After you sell your stock, you cannot buy stock on next day. (ie, cooldown 1 day)

**Example**

```text
prices = [1, 2, 3, 0, 2]
maxProfit = 3
transactions = [buy, sell, cooldown, buy, sell]
```

## 推荐算法

**买入时只用前天的空仓余额，留出一天冷冻期**

每天结束时分别记录空仓和持股的最大余额。今天空仓，可能昨天就空仓，也可能今天卖出。今天持股，可能沿用昨天的持股，也可能今天买入。买入不能接在昨天的卖出之后，所以要从前天的空仓余额扣除今天的股价。按天向前计算，先算两个新状态再移动日期。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若没有价格，返回 0
首日空仓余额 ← 0，首日持股余额 ← −首日价格，首日之前空仓余额 ← 0
从第二天开始依次读取价格 p：
    今日空仓 ← 较大值(昨日空仓, 昨日持股 + p)
    今日持股 ← 较大值(昨日持股, 前天空仓 − p)
    保留昨日空仓作为下一轮的前天空仓
    用今日空仓和今日持股替换昨日的两项余额
返回最后一天的空仓余额
```

## Solution

```java
class Solution {
	public int maxProfit(int[] prices) {
		if (prices.length == 0) return 0;
		long cash = 0, hold = -(long) prices[0], twoDaysAgo = 0;
		for (int i = 1; i < prices.length; i++) {
			long nextCash = Math.max(cash, hold + prices[i]);
			long nextHold = Math.max(hold, twoDaysAgo - prices[i]);
			twoDaysAgo = cash;
			cash = nextCash;
			hold = nextHold;
		}
		return Math.toIntExact(cash);
	}
}
```

## 原有笔记与解法

### 原始笔记

1. 定义状态
	hold[i] : 第i天 hold股票的最大profit
	unhold[i] : 第i天不hold股票的最大profit
    2. Target: unhold[n - 1]

    3. Base Case:
        hold[0] = -prices[0]
        hold[1] = max(-prices[1], -prices[0])
        unhold[0] = 0

    4. 状态转移
        hold[i] 取以下情况最大值
            1. 第i天买入	        unhold[i - 2] - prices[i]
            2. 第i天没有买入         hold[i - 1]
        unhold[i] 取一下情况最大值
            1. 第i天有卖出           hold[i - 1] + prices[i]
            2. 第i天没有卖出	     unhold[i - 1]

    Time: O(n)
    Space: O(n) ---> O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public int maxProfit(int[] prices) {
      // Write your solution here
      int n = prices.length;
      if(n == 0) return 0;
      int[] hold = new int[n];
      int[] unhold = new int[n];
      
      hold[0] = -prices[0];
      
      for(int i = 1; i < n; i++){
        if(i == 1){
          hold[i] = Math.max(hold[i - 1], -prices[1]);
        } else {
          hold[i] = Math.max(hold[i - 1], unhold[i - 2] - prices[i]);
        }
        unhold[i] = Math.max(unhold[i - 1], hold[i - 1] + prices[i]);
      }
      
      return unhold[n - 1];
    }
  }
```
