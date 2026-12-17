# Cutting Wood I

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 4 - Advanced |

## Problem

There is a wooden stick with length L >= 1, we need to cut it into pieces, where the cutting positions are defined in an int array A.

```text
The positions are guaranteed to be in ascending order in the range of [1, L - 1].
```

The cost of each cut is the length of the stick segment being cut. Determine the minimum total cost to cut the stick into the defined pieces.

**Examples**

```text
L = 10, A = {2, 4, 7}, the minimum total cost is 10 + 4 + 6 = 20 (cut at 4 first then cut at 2 and cut at 7)
```

## 推荐算法

**把木棒两端加入切点序列，枚举每一段的第一刀**

`D(i,j)` 表示切完坐标 `p[i]` 和 `p[j]` 之间所有指定切点的最低费用。相邻坐标之间无须再切，费用为 0。第一刀无论选哪一点都要付当前木段的实际长度，切开后左右两段的操作互不影响。按切点下标间距递增填表，算费用时要用坐标差而非下标差。

有 k 个切点时，时间 O((k+1)³)，额外空间 O((k+1)²)。

## 伪代码

```text
按给定顺序把切点放在坐标 0 和 length 之间，得到 p
所有相邻坐标之间的费用设为 0
将左右端点的下标间距从 2 增至 k+1：
    枚举间距相符的端点 i、j：
        本段费用 ← 正无穷
        逐个尝试 i 和 j 之间的切点 t 作为第一刀：
            候选 ← p[j]−p[i] + D(i,t) + D(t,j)
            保留较便宜的候选作为 D(i,j)
返回整根木棒的费用 D(0,k+1)
```

## Solution

```java
class Solution {
	public int minCost(int[] cuts, int length) {
		int n = cuts.length + 2;
		int[] p = new int[n];
		System.arraycopy(cuts, 0, p, 1, cuts.length);
		p[n - 1] = length;
		long[][] cost = new long[n][n];
		for (int gap = 2; gap < n; gap++) {
			for (int i = 0; i + gap < n; i++) {
				int j = i + gap;
				cost[i][j] = Long.MAX_VALUE;
				for (int t = i + 1; t < j; t++) {
					long candidate = p[j] - p[i] + cost[i][t] + cost[t][j];
					cost[i][j] = Math.min(cost[i][j], candidate);
				}
			}
		}
		return Math.toIntExact(cost[0][n - 1]);
	}
}
```

## 原有笔记与解法

### 原始笔记

类似于 burst balloons

### 原始代码（仅供对照）

```java
public class Solution {
    public int minCost(int[] cuts, int length) {
      // Write your solution here
      List<Integer> A = new ArrayList<>();
      for(int a : cuts) A.add(a);
  
      A.add(0);
      A.add(length);
      Collections.sort(A);
      int n = A.size();
      int[][] dp = new int[n][n];
        
      for(int d = 2; d < n; d++){                   //计算粒度
        for(int i = 0; i < n - d; i++){             //i为左边界         j为右边界
          int j = i + d;
          dp[i][j] = 1000000000;
          for(int k = i + 1; k < j; k++){           //左右之间走一遍
            dp[i][j] = Math.min(dp[i][j], dp[i][k] + dp[k][j] + A.get(j) - A.get(i));
          }
        }
      }
  
      return dp[0][n - 1];
    }
  }
```
