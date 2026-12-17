# Paint House

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 2 - Medium |

## Problem

There are a row of n houses, each house can be painted with one of the three colors: red, blue or green. The cost of painting each house with a certain color is different. You have to paint all the houses such that no two adjacent houses have the same color.

The cost of painting each house with a certain color is represented by a n x 3 cost matrix.

```text
For example, costs[0][0] is the cost of painting house 0 with color red;
costs[1][2] is the cost of painting house 1 with color green, and so on...
```

Find the minimum cost to paint all houses.

**Note**

- All costs are positive integers.

## 推荐算法

**分别记录以红、蓝、绿结尾的最低总价**

按房屋顺序处理，三个状态表示涂完当前前缀且末间为指定颜色时的最低总价。空前缀的费用都是 0。如果本间涂红，前一间只能是蓝或绿，取两者中较低的总价再加本间的红色费用。其余颜色同理。三项新费用都算完再覆盖旧值，避免用到本间刚更新的状态。

时间 O(n)，额外空间 O(1)，不改写费用矩阵。

## 伪代码

```text
红、蓝、绿三种结尾的最低总价都设为 0
逐间读取三种颜色的费用：
    新红 ← 本间红色费用 + 较小值(蓝, 绿)
    新蓝 ← 本间蓝色费用 + 较小值(红, 绿)
    新绿 ← 本间绿色费用 + 较小值(红, 蓝)
    同时把红、蓝、绿换成新红、新蓝、新绿
返回三项总价中的最小值
```

## Solution

```java
class Solution {
	public int minCost(int[][] costs) {
		long red = 0, blue = 0, green = 0;
		for (int[] row : costs) {
			long nextRed = row[0] + Math.min(blue, green);
			long nextBlue = row[1] + Math.min(red, green);
			long nextGreen = row[2] + Math.min(red, blue);
			red = nextRed;
			blue = nextBlue;
			green = nextGreen;
		}
		return Math.toIntExact(Math.min(red, Math.min(blue, green)));
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
stright forward   画出来一个二维数组 n 行 3 列
```

太复杂

### 原始代码（仅供对照）

```java
public class Solution {
    public int minCost(int[][] costs) {
      // Write your solution here
      int num = costs.length;
      if(num == 0) return 0;
  
      int[][] miniCost = new int[num][3];
  
      for(int i = 0; i < num; i++){
        for(int j = 0; j < 3; j++){
          if(i == 0) miniCost[i][j] = costs[i][j];
          else{
            int min = Integer.MAX_VALUE;
            for(int k = 0; k < 3; k++){
              if(j != k) min = Math.min(min, miniCost[i - 1][k]);
            }
            miniCost[i][j] = costs[i][j] + min;
          }
        }
      }
  
      return Math.min(Math.min(miniCost[num - 1][0], miniCost[num - 1][1]), miniCost[num - 1][2]);
    }
  }

// Good
public int minCost(int[][] costs) {
    if(costs==null||costs.length==0){
        return 0;
    }
    for(int i=1; i<costs.length; i++){
        costs[i][0] += Math.min(costs[i-1][1],costs[i-1][2]);
        costs[i][1] += Math.min(costs[i-1][0],costs[i-1][2]);
        costs[i][2] += Math.min(costs[i-1][1],costs[i-1][0]);
    }
    int n = costs.length-1;
    return Math.min(Math.min(costs[n][0], costs[n][1]), costs[n][2]);
}
```
