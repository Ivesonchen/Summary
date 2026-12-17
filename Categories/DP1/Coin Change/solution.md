# Coin Change

| Field | Value |
| --- | --- |
| Category | DP1 |

## Problem

You are given an integer array coins representing coins of different denominations and an integer amount representing a total amount of money.

Return the fewest number of coins that you need to make up that amount. If that amount of money cannot be made up by any combination of the coins, return -1.

You may assume that you have an infinite number of each kind of coin.

## 推荐算法

**枚举最后一枚硬币，按金额递增求最少枚数**

`fewest[x]` 是凑出金额 x 所需的最少枚数，0 元需要 0 枚，其他金额起初不可达。若最后一枚面值为 c，之前必须能凑出 `x−c`。正面值保证这个金额更小，按金额递增时已经算好。旧方案可以用过面值 c，因为每种硬币都能重复使用。

设金额为 A，有 k 种硬币。时间 O(A(k+1)+1)，额外空间 O(A+1)。

## 伪代码

```text
若金额小于 1，返回 0
将最少枚数表填为 −1，仅把金额 0 的枚数设为 0
对金额 x 从 1 递增到目标金额：
    枚举不超过 x 的每个正面值 c：
        若 x−c 不可达，跳过
        候选枚数 ← 凑出 x−c 的最少枚数 + 1
        若 x 尚不可达或候选枚数更少，更新表中 x 的值
返回目标金额的最少枚数，不可达时仍为 −1
```

## Solution

```java
import java.util.Arrays;

class Solution {
	public int coinChange(int[] coins, int amount) {
		if (amount < 1) return 0;
		int[] fewest = new int[amount + 1];
		Arrays.fill(fewest, -1);
		fewest[0] = 0;
		for (int x = 1; x <= amount; x++) {
			for (int coin : coins) {
				if (coin <= 0 || coin > x || fewest[x - coin] == -1) continue;
				int candidate = fewest[x - coin] + 1;
				if (fewest[x] == -1 || candidate < fewest[x]) {
					fewest[x] = candidate;
				}
			}
		}
		return fewest[amount];
	}
}
```

## 原有笔记与解法

### 原始笔记

recursive

### 原始代码（仅供对照）

```java
public class Solution {
  public int coinChange(int[] coins, int amount) {
      if(amount<1) return 0;
      return helper(coins, amount);
  }
  
  private int helper(int[] coins, int rem, int[] count) { // rem: remaining coins after the last step; count[rem]: minimum number of coins to sum up to rem
      if(rem<0) return -1; // not valid
      if(rem==0) return 0; // completed
      // if(count[rem-1] != 0) return count[rem-1]; // already computed, so reuse
      int min = Integer.MAX_VALUE;
      for(int coin : coins) {
          int res = helper(coins, rem-coin, count);
          if(res>=0 && res < min)
              min = 1+res;
      }

      return (min==Integer.MAX_VALUE) ? -1 : min;
  }
}

// recursive + memo
public class Solution {
  public int coinChange(int[] coins, int amount) {
      if(amount<1) return 0;
      return helper(coins, amount, new int[amount]);
  }
  
  private int helper(int[] coins, int rem, int[] count) { // rem: remaining coins after the last step; count[rem]: minimum number of coins to sum up to rem
      if(rem<0) return -1; // not valid
      if(rem==0) return 0; // completed
      if(count[rem-1] != 0) return count[rem-1]; // already computed, so reuse
      int min = Integer.MAX_VALUE;
      for(int coin : coins) {
          int res = helper(coins, rem-coin, count);
          if(res>=0 && res < min)
              min = 1+res;
      }
      count[rem-1] = (min==Integer.MAX_VALUE) ? -1 : min;
      return count[rem-1];
  }
  }
```
