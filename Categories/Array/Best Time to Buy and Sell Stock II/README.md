# Best Time to Buy and Sell Stock II

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

和Stock I 的区别：可以买卖多次，求总和的最大盈利.

## Approach

Greedy

## Solution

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
