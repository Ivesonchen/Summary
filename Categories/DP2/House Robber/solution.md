# House Robber

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/house-robber/discuss/156523/From-good-to-great.-How-to-approach-most-of-DP-problems> |

## Problem

You are a skilled robber planing to rob houses along a street. Each house has a certain amount of gold in it, but if you rob two adjacent houses the security system will automatically contact the police.

Given a list of non-negative integers representing the amount of gold in each house, return the maximum amount of gold you can rob without being caught.

**Example**

```text
Input: [1,5,6,7]
```

- Output: 12

- Explanation: You can either rob house 0 and house 2 (1 + 6 = 7) or you can rob house 1 and 3 (5 + 7 = 12)

- https://leetcode.com/problems/house-robber/discuss/156523/From-good-to-great.-How-to-approach-most-of-DP-problems.

## 推荐算法

**按街道顺序比较选与不选当前房屋的收益**

设 `F(i)` 是前 i 间房能取得的最大总额。空前缀的收益为 0。不选第 i 间，收益是 `F(i−1)`。选它就得跳过相邻的前一间，因此最多得到 `F(i−2)` 加上本间金额。两种方案都合法，取较大值。从左往右只需保留最近两项。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
尚未选房时，两个前缀的最优值 a、b 都为 0
从左到右读取第 i 间房的金额 x：
    选本间 ← 前 i−2 间的最优值 a + x
    本轮最优 ← 较大值(前 i−1 间的最优值 b, 选本间)
    同时更新 (a, b) ← (b, 本轮最优)
返回处理完整条街后的最优值 b
```

## Solution

```java
class Solution {
	public int rob(int[] num) {
		long twoBack = 0, oneBack = 0;
		for (int x : num) {
			long take = twoBack + x;
			long best = Math.max(oneBack, take);
			twoBack = oneBack;
			oneBack = best;
		}
		return Math.toIntExact(oneBack);
	}
}
```

## 原有笔记与解法

### 原始笔记

这是一个多阶段最优化问题，且要走到最底部才能知道答案，因此广搜排除，只剩下贪心和动规。贪心明显要排除，只剩下动规。

```text
设状态 f[i] 为到位置i时能抢到的金钱最大和，那么状态转移方程如下：

f[i]=max(f[i-1], f[i-2] + nums[i])

其含义是，如果不选择i，则抢到的钱是f[i-1]，如果选择i，则能抢到的钱是f[i-2] + nums[i]。
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int rob(int[] num) {
      // Write your solution here
      int len = num.length;
      if(num == null || len == 0) return 0;
      if(len == 1) return num[0];
      int[] dp = new int[len];
  
      dp[0] = num[0];
      dp[1] = Math.max(num[0], num[1]);
  
      for(int i = 2; i < len; i++){
        dp[i] = Math.max(dp[i - 1], dp[i - 2] + num[i]);
      }
  
      return dp[len - 1];
    }
  }

  /**
   * 在状态转移方程中，我们可以发现 f[i]仅仅依赖前两项，因此用两个整数变量即可代替一位数组，将空间复杂度降为O(1)。
   * Rolling array
   */

   // House Robber
// Time Complexity: O(n), Space Complexity: O(1)
public class Solution {
    public int rob(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];

        int even = nums[0];
        int odd = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; ++i) {
            if (i % 2 == 0) {
                even = Math.max(even + nums[i], odd);
            } else {
                odd = Math.max(odd + nums[i], even);
            }
        }
        return Math.max(even, odd);
    }
}

// 1    2   3   4   5   6   7   8   9
// pre cur  x
// 思想就是 要pre + x 还是 只要 cur
public int rob(int[] num) {
    int prevMax = 0;
    int currMax = 0;
    for (int x : num) {
        int temp = currMax;
        currMax = Math.max(prevMax + x, currMax);
        prevMax = temp;
    }
    return currMax;
}
```
