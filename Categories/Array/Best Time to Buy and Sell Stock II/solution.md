# Best Time to Buy and Sell Stock II

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

和Stock I 的区别：可以买卖多次，求总和的最大盈利.

## 推荐算法

**不限交易次数，累加所有相邻两天的涨幅**

一笔跨多天的利润等于这段时间每天的价差之和。只取正价差就不会承担任何下跌损失。连续上涨的几天合成一笔交易收益不变，所以这个总数可以只持有一股来实现。

时间 O(n)，额外空间 O(1)。总利润以 long 累计，返回时检查 int 范围。

## 伪代码

```text
总利润 ← 0
从第二天到最后一天：
    价差 ← 今天的价格 − 昨天的价格
    如果价差为正，就把价差加到总利润中
返回总利润
```

## Solution

```java
class Solution {
    public int maxProfit(int[] prices) {
        long profit = 0;
        for (int i = 1; i < prices.length; i++) {
            long change = (long) prices[i] - prices[i - 1];
            if (change > 0) profit += change;
        }
        return Math.toIntExact(profit);
    }
}
```

## 原有笔记与解法

### 原始笔记

Greedy

### 原始代码（仅供对照）

```java
*/
class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length == 0) {
            return 0;
        }
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }
        return profit;
    }
}

/*
- Greedy, 每次有相邻的diff符合profit条件, 就卖了, 最后把所有的diff加在一起. 计算delta, 其实简单粗暴, 也还不错.
*/
```
