# Buy Stock II

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 2 - Medium |

## Problem

Given an array of positive integers representing a stock’s price on each day. On each day you can only make one operation: either buy or sell one unit of stock, you can make as many transactions you want, but at any time you can only hold at most one unit of stock. Determine the maximum profit you can make.

**Assumptions**

- The give array is not null and is length of at least 2

**Examples**

```text
{2, 3, 2, 1, 4, 5}, the maximum profit you can make is (3 - 2) + (5 - 1) = 5
```

## 推荐算法

**不限交易次数时，累加相邻两天的正价差**

一笔交易的收益等于持有期间所有相邻价差之和。最多持有一股，任何一天的涨幅都不能重复获得，所以所有正价差之和是上界。把每段连续上涨合成一次买卖，就能取得这个上界，也不需要在同一天先卖再买。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
累计收益 ← 0
从第二天开始，逐日比较今天和昨天的价格：
    涨幅 ← 今天的价格 − 昨天的价格
    只有涨幅为正时，才把它加到累计收益中
返回累计收益
```

## Solution

```java
class Solution {
	public int maxProfit(int[] array) {
		long profit = 0;
		for (int i = 1; i < array.length; i++) {
			long change = (long) array[i] - array[i - 1];
			if (change > 0) profit += change;
		}
		return Math.toIntExact(profit);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int maxProfit(int[] array) {
      // Write your solution here
      int res = 0;
  
      for(int i = 1; i < array.length; i++){
        int dis = array[i] - array[i - 1];
        if(dis > 0){
          res += dis;
        }
      }
      return res;
    }
}
```
