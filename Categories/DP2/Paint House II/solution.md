# Paint House II

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/paint-house-ii/solution/> |

## Problem

There are a row of n houses, each house can be painted with one of the k colors. The cost of painting each house with a certain color is different. You have to paint all the houses such that no two adjacent houses have the same color.

The cost of painting each house with a certain color is represented by a n x k cost matrix.

```text
For example, costs[0][0] is the cost of painting house 0 with color 0;
costs[1][2] is the cost of painting house 1 with color 2, and so on...
```

Find the minimum cost to paint all houses.

**Note**

- All costs are positive integers.

- Optimization solution https://leetcode.com/problems/paint-house-ii/solution/

## 推荐算法

**保存不同结尾颜色的最低和次低总价**

给本间选颜色 c 时，前一间只需排除同色。如果上一行的最低总价来自 c，就用另一种颜色的次低总价，否则直接用最低价。次低价可以和最低价相等，关键是颜色不同。每行先读上一行的两个结果，扫完所有颜色才替换它们。题面未给出无法着色的返回值，这里约定为 −1。

有 n 间房、k 种颜色时，时间 O(nk)，额外空间 O(1)。

## 伪代码

```text
没有房屋时返回 0；没有颜色或多间房只有一种颜色时返回 −1
空前缀的最低价和次低价都为 0，最低价没有对应颜色
从第一间房开始逐行处理：
    把本行最低价和次低价都设为正无穷
    对本行每种颜色 c：
        若 c 是上行最低价的颜色，取上行次低价，否则取上行最低价
        候选总价 ← 取出的价格 + 本间涂 c 的费用
        若候选比本行最低价小，把原最低价移到次低价，记下新的最低价和颜色
        否则尝试用候选降低本行次低价
    保留本行两项价格和最低价颜色，供下一间使用
返回最后一行的最低价
```

## Solution

```java
class Solution {
	public int minCostII(int[][] costs) {
		if (costs.length == 0) return 0;
		int k = costs[0].length;
		if (k == 0 || (k == 1 && costs.length > 1)) return -1;
		long best = 0, second = 0;
		int color = -1;
		for (int[] row : costs) {
			long nextBest = Long.MAX_VALUE, nextSecond = Long.MAX_VALUE;
			int nextColor = -1;
			for (int c = 0; c < k; c++) {
				long total = (c == color ? second : best) + row[c];
				if (total < nextBest) {
					nextSecond = nextBest;
					nextBest = total;
					nextColor = c;
				} else {
					nextSecond = Math.min(nextSecond, total);
				}
			}
			best = nextBest;
			second = nextSecond;
			color = nextColor;
		}
		return Math.toIntExact(best);
	}
}
```

## 原有笔记与解法

### 原始笔记

O(nk^2)

### 原始代码（仅供对照）

```java
public class Solution {
    public int minCostII(int[][] costs) {
      // Write your solution here
        int num = costs.length;
        if(num == 0) return 0;
        int K = costs[0].length;
    
        int[][] miniCost = new int[num][K];
    
        for(int i = 0; i < num; i++){
          for(int j = 0; j < K; j++){
            if(i == 0) miniCost[i][j] = costs[i][j];
            else{
              int min = Integer.MAX_VALUE;
              for(int k = 0; k < K; k++){
                if(j != k) min = Math.min(min, miniCost[i - 1][k]);
              }
              miniCost[i][j] = costs[i][j] + min;
            }
          }
        }
        int res = Integer.MAX_VALUE;
        for(int ele : miniCost[num - 1]){
          res = Math.min(res, ele);
        }
    
        return res;
    }
  }
```
