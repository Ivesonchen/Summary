# Buy Stock I

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 1 - Basic |

## Problem

Given an array of positive integers representing a stock’s price on each day. On each day you can only make one operation: either buy or sell one unit of stock and you can make at most 1 transaction. Determine the maximum profit you can make.

**Assumptions**

- The given array is not null and is length of at least 2.

**Examples**

```text
{2, 3, 2, 1, 4, 5}, the maximum profit you can make is 5 - 1 = 4
```

## 推荐算法

**枚举卖出日，只保留此前最低买价**

至多做一笔交易。固定今天卖出时，买入价格越低，利润越高。用首日价格初始化最低买价，从第二天开始，先用过去的最低价计算卖出利润，再把今天的价格纳入最低价。这样买入日一定早于卖出日。允许不交易，所以最低收益是 0。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若不足两天，返回 0
最低买价 ← 首日价格，最大利润 ← 0
从第二天开始依次读取价格 p：
    用 p−最低买价 更新最大利润
    若 p 更低，把最低买价改为 p
返回最大利润
```

## Solution

```java
class Solution {
	public int maxProfit(int[] array) {
		if (array.length < 2) return 0;
		int low = array[0], best = 0;
		for (int i = 1; i < array.length; i++) {
			best = Math.max(best, array[i] - low);
			low = Math.min(low, array[i]);
		}
		return best;
	}
}
```

## 原有笔记与解法

### 原始笔记

min stands for pre min value; caculate profit every time and update pre min value;

### 原始代码（仅供对照）

```java
public class Solution {
    public int maxProfit(int[] array) {
      // Write your solution here
      int len = array.length;
      if(len == 0) return 0;
  
      int min = array[0];
      int res = 0;
      for(int i = 1; i < len; i++){
        min = Math.min(min, array[i]);
        res = Math.max(array[i] - min, res);
      }
      return res;
    }
  }
```
