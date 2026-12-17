# Buy Stock III

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/solution/> |

## Problem

Given an array of positive integers representing a stock’s price on each day. On each day you can only make one operation: either buy or sell one unit of stock, at any time you can only hold at most one unit of stock, and you can make at most 2 transactions in total. Determine the maximum profit you can make.

**Assumptions**

- The give array is not null and is length of at least 2

**Examples**

```text
{2, 3, 2, 1, 4, 5, 2, 11}, the maximum profit you can make is (5 - 1) + (11 - 2) = 13
```

- https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/solution/

## 推荐算法

**用四个余额记录最多一笔和最多两笔交易的最优结果**

对买入次数上限 1 和 2，分别记录收盘时空仓和持有一股的最大现金余额。上限不必用满，所以第一天两种空仓余额都是 0，两种持股余额都是负的首日价格。卖出要从昨天持股的状态转来，买入要从昨天少一次买入额度的空仓状态转来。按上限从大到小、先卖后买更新，避免同日执行两次操作。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若不足两天，返回 0
空仓1、空仓2 都设为 0，持股1、持股2 都设为 −首日价格
依次读取第二天起的价格 p：
    空仓2 ← 较大值(空仓2, 持股2 + p)
    持股2 ← 较大值(持股2, 空仓1 − p)
    空仓1 ← 较大值(空仓1, 持股1 + p)
    持股1 ← 较大值(持股1, −p)
返回空仓2
```

## Solution

```java
class Solution {
	public int maxProfit(int[] array) {
		if (array.length < 2) return 0;
		long cash1 = 0, cash2 = 0;
		long hold1 = -(long) array[0], hold2 = hold1;
		for (int i = 1; i < array.length; i++) {
			long price = array[i];
			cash2 = Math.max(cash2, hold2 + price);
			hold2 = Math.max(hold2, cash1 - price);
			cash1 = Math.max(cash1, hold1 + price);
			hold1 = Math.max(hold1, -price);
		}
		return Math.toIntExact(cash2);
	}
}
```

## 原有笔记与解法

### 原始笔记

Here, the oneBuy keeps track of the lowest price, and oneBuyOneSell keeps track of the biggest profit we could get. Then the tricky part comes, how to handle the twoBuy? Suppose in real life, you have bought and sold a stock and made $100 dollar profit. When you want to purchase a stock which costs you $300 dollars, how would you think this? You must think, um, I have made $100 profit, so I think this $300 dollar stock is worth $200 FOR ME since I have hold $100 for free. There we go, you got the idea how we calculate twoBuy!! We just minimize the cost again!! The twoBuyTwoSell is just making as much profit as possible.

### 原始代码（仅供对照）

```java
public class Solution {
    public int maxProfit(int[] array) {
      // Write your solution here
      int oneBuy = Integer.MAX_VALUE;
      int oneBuyOneSell = 0;
      int twoBuy = Integer.MAX_VALUE;
      int twoBuyTwoSell = 0;
  
      for(int price: array){
        oneBuy = Math.min(oneBuy, price);
        oneBuyOneSell = Math.max(oneBuyOneSell, price - oneBuy);
        twoBuy = Math.min(twoBuy, price - oneBuyOneSell);
        twoBuyTwoSell = Math.max(twoBuyTwoSell, price - twoBuy);
      }
  
      return twoBuyTwoSell;
    }
  }
```
