# Climbing Stairs

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 2 - Medium |

## Problem

There are in total n steps to climb until you can reach the top. You can climb 1 or 2 steps a time. Determine the number of ways you can do that.

**Example**

- Input: n = 4, Return 5.

## 推荐算法

**按最后一步分类，只保留前两级的走法数**

到第 1 级有 1 种走法，到第 2 级有 2 种。此后到第 `i` 级，最后一步只能从 `i−1` 跨一级，或从 `i−2` 跨两级。两类走法不重叠，数量可以相加。按台阶从低到高算即可。沿用原实现，0 级返回 0。

时间 O(n)，额外空间 O(1)。走法数按原接口用 `int` 表示。

## 伪代码

```text
若 n 不超过 2，返回 n
令 a = 1 表示到第 1 级的走法数，b = 2 表示到第 2 级的走法数
从第 3 级依次走到第 n 级：
    本级走法数 ← a + b
    同时更新 (a, b) ← (b, 本级走法数)
返回 b
```

## Solution

```java
class Solution {
	public int stairs(int n) {
		if (n <= 2) return n;
		int twoBack = 1, oneBack = 2;
		for (int i = 3; i <= n; i++) {
			int current = Math.addExact(oneBack, twoBack);
			twoBack = oneBack;
			oneBack = current;
		}
		return oneBack;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    // public int stairs(int n) {
    //   // Write your solution here
    //   if(n == 1) return 1;
    //   if(n == 2) return 2;
  
    //   return stairs(n - 1) + stairs(n - 2);
    // }
  
    public int stairs(int n){
      if(n <= 2) return n;
      int[] dp = new int[n];
  
      dp[0] = 1;
      dp[1] = 2;
  
      for(int i = 2; i < n; i++){
        dp[i] = dp[i - 1] + dp[i - 2];
      }
  
      return dp[n - 1];
    }
  }
```
