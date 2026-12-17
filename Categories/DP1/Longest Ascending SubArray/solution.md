# Longest Ascending SubArray

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 1 - Basic |

## Problem

Given an unsorted array, find the length of the longest subarray in which the numbers are in ascending order.

**Assumptions**

- The given array is not null

**Examples**

```text
{7, 2, 3, 1, 5, 8, 9, 6}, longest ascending subarray is {1, 5, 8, 9}, length is 4.

{1, 2, 3, 3, 4, 4, 5}, longest ascending subarray is {1, 2, 3}, length is 3.
```

## 推荐算法

**比较相邻元素，记录当前连续递增段的长度**

子数组不能跳过中间元素。以位置 i 结尾的最长递增段只有在当前数严格大于前一个数时才能延长，否则只能从当前数重新开始。相等也会中断递增。按下标顺序扫描，保留最长的一段即可。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
若数组为空，返回 0
先把首元素看作长度为 1 的一段，最长长度也设为 1
从第二个位置 i 开始向右扫描：
    若 array[i] > array[i−1]，当前段长度加一
    否则把当前段长度重置为 1
    用当前段长度更新最长长度
返回最长长度
```

## Solution

```java
class Solution {
	public int longest(int[] array) {
		if (array.length == 0) return 0;
		int run = 1, best = 1;
		for (int i = 1; i < array.length; i++) {
			run = array[i] > array[i - 1] ? run + 1 : 1;
			best = Math.max(best, run);
		}
		return best;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
    {7, 2, 3, 1, 5, 8, 9, 6}
     1  1  2  1  2  3  4  1    生成这样一个数组  维持一个 global Max value
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int longest(int[] array) {
      // Write your solution here
      if(array == null || array.length == 0) return 0;
      int res = 1;
      int[] dp = new int[array.length];
      dp[0] = 1;
      for(int i = 1; i < array.length; i++){
        if(array[i] > array[i - 1]){
          dp[i] = dp[i - 1] + 1;
          res = Math.max(res, dp[i]);
        } else {
          dp[i] = 1;
        }
      }
      return res;
    }
  }
```
