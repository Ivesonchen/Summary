# Burst Balloons

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 4 - Advanced |
| Source | <https://www.youtube.com/watch?v=_4qGDebH_ws><br><https://github.com/grandyang/leetcode/issues/312> |

## Problem

Given n balloons, indexed from 0 to n-1. Each balloon is painted with a number on it represented by array nums.

```text
You are asked to burst all the balloons. If the you burst balloon i you will get nums[left] * nums[i] * nums[right] coins.
```

Here left and right are adjacent indices of i. After the burst, the left and right then becomes adjacent.

Find the maximum coins you can collect by bursting the balloons wisely.

**Note**

```text
(1) You may imagine nums[-1] = nums[n] = 1. They are not real therefore you can not burst them.
(2) 0 ≤ n ≤ 500, 0 ≤ nums[i] ≤ 100
```

**Example**

```text
Given [4, 1, 3, 9]
```

- Return 165

```text
nums = [4,1,3,9] -->  [4,3,9] -->   [4,9]   -->   [9]  --> []
coins =  4*1*3      +  4*3*9      + 1*4*9      + 1*9*1   = 165
```

- https://www.youtube.com/watch?v=_4qGDebH_ws https://github.com/grandyang/leetcode/issues/312

## 推荐算法

**固定两端不动，枚举区间内最后一个戳破的气球**

`D(l,r)` 表示保留左右边界、戳完它们之间所有气球能得到的最多硬币。相邻边界之间没有气球，收益为 0。若 k 最后被戳破，它在此之前隔开了左右两段，两段可独立求最优解。最后 k 的邻居恰好是 l 和 r，因此这一步的收益也已确定。由短区间算到长区间即可。

有 n 个气球时，时间 O((n+1)³)，额外空间 O((n+1)²)。题设范围内总收益不超过 5 亿。

## 伪代码

```text
在数组左右各补一个值为 1 的固定边界，得到 a
区间最大收益表 D 初始全为 0
让边界距离从 2 递增到 n+1：
    枚举该距离下的每对边界 l、r：
        依次假设中间每个气球 k 最后被戳破：
            先得到左右两段收益 D(l,k) + D(k,r)
            再加最后一次收益 a[l] × a[k] × a[r]
            用总收益更新 D(l,r) 的最大值
返回 D(0,n+1)
```

## Solution

```java
class Solution {
	public int maxCoins(int[] nums) {
		int n = nums.length;
		int[] a = new int[n + 2];
		a[0] = a[n + 1] = 1;
		System.arraycopy(nums, 0, a, 1, n);
		int[][] best = new int[n + 2][n + 2];
		for (int width = 2; width <= n + 1; width++) {
			for (int l = 0; l + width <= n + 1; l++) {
				int r = l + width;
				for (int k = l + 1; k < r; k++) {
					int coins = best[l][k] + best[k][r] + a[l] * a[k] * a[r];
					best[l][r] = Math.max(best[l][r], coins);
				}
			}
		}
		return best[0][n + 1];
	}
}
```

## 原有笔记与解法

### 原始笔记

To-Do

### 原始代码（仅供对照）

```java
public class Solution {
    public int maxCoins(int[] nums) {
      // Write your solution here
      int n = nums.length;
      int[] array = new int[n + 2];
  
      array[0] = 1;
      for(int i = 0; i < n; i++){
        array[i + 1] = nums[i];
      }
      array[array.length - 1] = 1;
  
      int[][] dp = new int[n + 2][n + 2];
  
      for(int len = 1; len <= n; len ++){           //计算粒子的大小        不断地放大计算粒子的大小 最后结果就是 1 ~ n
        for(int i = 1; i <= n - len + 1; ++i){      // i 为左区间   j为右区间
          int j = i + len - 1;
          for(int k = i; k <= j; k++){
            dp[i][j] = Math.max(dp[i][j], dp[i][k - 1] + dp[k + 1][j] + array[k] * array[i - 1] * array[j + 1]);
          }
        }
      }
  
      return dp[1][n];
    }
  }
```
