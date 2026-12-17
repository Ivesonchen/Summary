# Ascending Triple I

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 1 - Basic |
| Source | <https://leetcode.com/problems/longest-increasing-subsequence/solution/> |

## Problem

```text
Determine if the given integer array has three indices such that i < j < k and a[i] < a[j] < a[k].
```

**Assumptions**

- The given array is not null.

**Examples**

```text
{1, 5, 2, 4}, return true since i = 0, j = 2, k = 3

{4, 3, 2, 1}, return false
```

- https://leetcode.com/problems/longest-increasing-subsequence/solution/

## 推荐算法

**贪心保留单个数和递增数对的最小末尾**

只需知道能否再接上第三个数。`first` 是已读部分的最小值，`second` 是所有严格递增数对中最小的第二个数，初始都不存在。更新 `second` 时，前面一定有更小的数。即使后来 `first` 变小，原来的数对仍然存在。因此一旦读到大于 `second` 的数，就找到了按下标递增的三元组。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
把 first 和 second 都设为大于任何输入值的数
从左向右读取 x：
    若 x ≤ first，用 x 更新 first
    否则若 x ≤ second，用 x 作为更小或相等的数对末尾
    否则 x 可以接在已有递增数对后，返回真
遍历结束仍未找到第三个数，返回假
```

## Solution

```java
class Solution {
	public boolean existIJK(int[] array) {
		long first = Long.MAX_VALUE, second = Long.MAX_VALUE;
		for (int x : array) {
			if (x <= first) first = x;
			else if (x <= second) second = x;
			else return true;
		}
		return false;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
对于每个位置i 往前找位置j上  先比较 如果满足ascending order 在 dp[j]基础上+1   在j循环过程中取最大，  并且最终res 要取dp[i] 中的最大
```

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean existIJK(int[] array) {
      // Write your solution here
      if(array.length < 3) return false;
      int[] dp = new int[array.length];
      dp[0] = 1;
      int res = 0;
      for(int i = 1; i < array.length; i++){
        int maxLen = 0;
        for(int j = 0; j < i; j++){
          if(array[i] > array[j]){
            maxLen = Math.max(maxLen, dp[j]);
          }
        }
        dp[i] = maxLen + 1;
        res = Math.max(res, dp[i]);
      }
      return res >= 3;
    }
  }
```
