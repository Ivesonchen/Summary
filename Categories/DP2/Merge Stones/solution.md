# Merge Stones

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 4 - Advanced |
| Source | <https://leetcode-cn.com/problems/minimum-cost-to-merge-stones/solution/> |

## Problem

We have a list of piles of stones, each pile of stones has a certain weight, represented by an array of integers. In each move, we can merge two adjacent piles into one larger pile, the cost is the sum of the weights of the two piles. We merge the piles of stones until we have only one pile left. Determine the minimum total cost.

**Assumptions**

- stones is not null and is length of at least 1

**Examples**

```text
{4, 3, 3, 4}, the minimum cost is 28
```

- merge first 4 and first 3, cost 7

- merge second 3 and second 4, cost 7

- merge two 7s, cost 14

- total cost = 7 + 7 + 14 = 28

- https://leetcode-cn.com/problems/minimum-cost-to-merge-stones/solution/

## 推荐算法

**按最后一次相邻合并划分区间，用前缀和算重量**

`D(l,r)` 是把下标 l 到 r 的石堆合成一堆的最低费用。单堆不用合并。每次只能合并相邻两堆，所以最后剩下的两堆一定分别来自两个连续子区间。枚举它们的分界点，先取两边费用之和的最小值，再加整段重量。按区间长度递增计算，所有子区间都已求解。

有 n 堆石头时，时间 O(n³)，额外空间 O(n²)。

## 伪代码

```text
计算前缀重量 P，P[0] 为 0，P[i] 表示前 i 堆的总重量
把每个单堆区间的费用设为 0
区间长度从 2 递增到 n：
    对每个闭区间 [l,r]：
        两边费用的最小和 ← 正无穷
        枚举分界点 k 从 l 到 r−1：
            用 D(l,k) + D(k+1,r) 更新最小和
        D(l,r) ← 最小和 + P[r+1] − P[l]
返回 D(0,n−1)
```

## Solution

```java
class Solution {
	public int minCost(int[] stones) {
		int n = stones.length;
		long[] prefix = new long[n + 1];
		for (int i = 0; i < n; i++) {
			prefix[i + 1] = prefix[i] + stones[i];
		}
		long[][] cost = new long[n][n];
		for (int len = 2; len <= n; len++) {
			for (int l = 0; l + len <= n; l++) {
				int r = l + len - 1;
				long best = Long.MAX_VALUE;
				for (int k = l; k < r; k++) {
					best = Math.min(best, cost[l][k] + cost[k + 1][r]);
				}
				cost[l][r] = best + (prefix[r + 1] - prefix[l]);
			}
		}
		return Math.toIntExact(cost[0][n - 1]);
	}
}
```

## 原有笔记与解法

### 原始笔记

To-Do

### 原始代码（仅供对照）

```java
public class Solution {
    public int minCost(int[] stones) {
      // Write your solution here
      int n = stones.length;
      int K = 2;
      if ((n - 1) % (K - 1) > 0) return -1;
  
      int[] prefix = new int[n+1];
      for (int i = 0; i <  n; i++)
          prefix[i + 1] = prefix[i] + stones[i];
  
      int[][] dp = new int[n][n];
      for (int m = K; m <= n; ++m)
          for (int i = 0; i + m <= n; ++i) {
              int j = i + m - 1;
              dp[i][j] = Integer.MAX_VALUE;
              for (int mid = i; mid < j; mid += K - 1)
                  dp[i][j] = Math.min(dp[i][j], dp[i][mid] + dp[mid + 1][j]);
              if ((j - i) % (K - 1) == 0)
                  dp[i][j] += prefix[j + 1] - prefix[i];
          }
      return dp[0][n - 1];
    }
  }
```
