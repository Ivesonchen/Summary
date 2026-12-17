# Buy Stock IV

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/discuss/54113/A-Concise-DP-Solution-in-Java> |

## Problem

Given an array of integers representing a stock’s price on each day. On each day you can only make one operation: either buy or sell one unit of stock, and at any time you can only hold at most one unit of stock, and you can make at most K transactions in total. Determine the maximum profit you can make.

**Assumptions**

- The give array is not null and is length of at least 2

**Examples**

```text
{2, 3, 2, 1, 4, 5, 2, 11}, K = 3, the maximum profit you can make is (3 - 2) + (5 - 1) + (11 - 2)= 14
```

- https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/discuss/54113/A-Concise-DP-Solution-in-Java

- & AlgoExpert

## 推荐算法

**按买入次数上限滚动更新持股和空仓余额**

`cash[t]` 和 `hold[t]` 是最多买入 t 次、当天结束时分别空仓和持股的最大余额。卖出不增加买入次数，买入要从 `cash[t−1]` 扣钱。每天倒序枚举 t，先算空仓再算持股，确保使用昨天的状态。每笔完整买卖至少需要两天，所以当 k 不小于天数的一半向下取整时，次数限制不起作用，直接累加各段涨幅。

若 0 < k < ⌊n/2⌋，时间 O(nk)，额外空间 O(k)。次数不限时，时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若不足两天或 k 不为正，返回 0
若 k ≥ ⌊n/2⌋，返回所有相邻两天正价差之和
第一天各空仓余额都是 0，各正额度的持股余额都是 −首日价格
从第二天起依次读取价格 p：
    对上限 t 从 k 倒数到 1：
        空仓[t] ← 较大值(空仓[t], 持股[t] + p)
        持股[t] ← 较大值(持股[t], 空仓[t−1] − p)
返回空仓[k]
```

## Solution

```java
import java.util.Arrays;

class Solution {
	public int maxProfit(int[] array, int k) {
		int n = array.length;
		if (n < 2 || k <= 0) return 0;
		if (k >= n / 2) {
			long profit = 0;
			for (int i = 1; i < n; i++) {
				profit += Math.max(0L, (long) array[i] - array[i - 1]);
			}
			return Math.toIntExact(profit);
		}
		long[] cash = new long[k + 1];
		long[] hold = new long[k + 1];
		Arrays.fill(hold, 1, k + 1, -(long) array[0]);
		for (int i = 1; i < n; i++) {
			long price = array[i];
			for (int t = k; t >= 1; t--) {
				cash[t] = Math.max(cash[t], hold[t] + price);
				hold[t] = Math.max(hold[t], cash[t - 1] - price);
			}
		}
		return Math.toIntExact(cash[k]);
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int maxProfit(int[] array, int k) {
      // Write your solution here
      int len = array.length;
  
      int[][] t = new int[k + 1][len];
      for(int i = 1; i <= k; i++){
        int tempMax = -array[0];
        for(int j = 1; j < len; j++){
          t[i][j] = Math.max(t[i][j - 1], array[j] + tempMax);    
          // 此处的最大值为 之前有最大收益且手中持有某股票 此时以当前价卖掉所获得的收益
          tempMax = Math.max(tempMax, t[i - 1][j - 1] - array[j]); 
          // tempMax 记录的是上一行中(0 <= tempMax <j) 最大收益 - price     就是之前拥有最大收益并且持有股票
        }
      }
  
      return t[k][len - 1];
    }
  }
```
