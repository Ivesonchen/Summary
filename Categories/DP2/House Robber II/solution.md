# House Robber II

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 2 - Medium |

## Problem

Note: This is an extension of House Robber.

After robbing those houses on that street, the thief has found himself a new place for his thievery so that he will not get too much attention. 'This time, all houses at this place are arranged in a circle. That means the first house is the neighbor of the last one. Meanwhile, the security system for these houses remain the same as for those in the previous street.

Given a list of non-negative integers representing the amount of money of each house, determine the maximum amount of money you can rob tonight without alerting the police.

## 推荐算法

**分别排除首间和末间，把环分成两条直街**

有至少两间房时，首尾相邻，合法方案一定漏掉其中至少一间。排除任一端后，只剩相邻两间不能同选的限制。对剩余区间从左到右计算前缀最优值，选当前房间就接上两间之前的最优值，不选就沿用上一项。两趟取最大值，不能相加。

两次扫描共用时间 O(n)，只传区间边界，不复制数组，额外空间 O(1)。

## 伪代码

```text
若没有房屋，返回 0；若只有一间，返回它的金额
计算一段直街的最大收益(起点, 终点)，终点不计入：
    前两项收益 a、b 都设为 0
    从起点依次处理到终点前一间 i：
        同时更新 (a, b) ← (b, 较大值(b, a + nums[i]))
    返回 b
不选末间 ← 直街收益(0, n−1)
不选首间 ← 直街收益(1, n)
返回两种收益中较大的一个
```

## Solution

```java
class Solution {
	public int rob(int[] nums) {
		int n = nums.length;
		if (n == 0) return 0;
		if (n == 1) return nums[0];
		long withoutLast = line(nums, 0, n - 1);
		long withoutFirst = line(nums, 1, n);
		return Math.toIntExact(Math.max(withoutLast, withoutFirst));
	}

	private long line(int[] nums, int start, int end) {
		long a = 0, b = 0;
		for (int i = start; i < end; i++) {
			long next = Math.max(b, a + nums[i]);
			a = b;
			b = next;
		}
		return b;
	}
}
```

## 原有笔记与解法

### 原始笔记

如果抢劫第一家，则不可以抢最后一家；否则，可以抢最后一家。因此，这个问题就转化成为了两趟动规，可以复用 "House Robber" 的代码。

O(n) O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public int rob(int[] nums) {
      // Write your solution here
      if(nums.length == 1) return nums[0];
  
      return Math.max(helper(nums, 0, nums.length - 2), helper(nums, 1, nums.length - 1));
    }
  
    public int helper(int[] nums, int start, int end){
        int preMax = 0;
        int curMax = 0;
  
        for(int i = start; i <= end; i++){
          int temp = curMax;
          curMax = Math.max(curMax, preMax + nums[i]);
          preMax = temp;
        }
        return curMax;
    }
  }
```
