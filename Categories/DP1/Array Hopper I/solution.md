# Array Hopper I

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 2 - Medium |

## Problem

```text
Given an array A of non-negative integers, you are initially positioned at index 0 of the array. A[i] means the maximum jump distance from that position (you can only jump towards the end of the array). Determine if you are able to reach the last index.
```

**Assumptions**

- The given array is not null and has length of at least 1.

**Examples**

```text
{1, 3, 2, 0, 3}, we are able to reach the end of array(jump to index 1 then reach the end of the array)

{2, 1, 1, 0, 2}, we are not able to reach the end of array
```

## 推荐算法

**贪心扩展从起点可达的最远下标**

每次可以跳不超过上限的任意距离，因此所有可达下标组成一段连续前缀。起初只确认下标 0 可达。在这段前缀内从左到右检查每个起跳点，并扩大右界。如果扫描位置已经超过右界，前面的点都不能跳过这个缺口，后面的跳力也用不上。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
最远可达下标 ← 0
从起点开始依次考察下标 i：
    如果 i 已超过最远可达下标，返回假
    用 i + array[i] 尝试扩大最远可达下标
    如果已覆盖末下标，返回真
扫描结束仍未到达末下标，返回假
```

## Solution

```java
class Solution {
	public boolean canJump(int[] array) {
		long farthest = 0;
		for (int i = 0; i < array.length; i++) {
			if (i > farthest) return false;
			farthest = Math.max(farthest, (long) i + array[i]);
			if (farthest >= array.length - 1) return true;
		}
		return false;
	}
}
```

## 原有笔记与解法

### 原始笔记

Option1 推动一个fastest的挡板 如果可以到达 (array.length - 1) 就说明可以return true 如果 到达 位置i 之后 新更新的fastest 没有大于 位置i ( <= i ) 就可以停止了

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean canJump(int[] array) {
      // Write your solution here
      int fastest = 0;
  
      for(int i = 0; i < array.length; i++){
        fastest = Math.max(array[i] + i, fastest);
        if(fastest >= array.length - 1) return true;
        if(fastest <= i) return false;
      }
  
      return true;
    }
}

/**
 * dp[0] = true;
 * i == [0 ~ end]
 * j == [0 ~ i]   dp[i] 代表了 位置i 能否被到达
 */
public boolean canJump(int[] nums){
    if(nums == null || nums.length == 0) return true;
    int n = nums.length;
    boolean[] dp = new boolean[n];
    dp[0] = true;

    for(int i = 1; i < n; i++){
        dp[i] = false;
        for(int j = 0; j < i; j++){           
            // 任何一个位置i 之前的位置([0 ~ i] 出现过 dp[j] == True 并且此位置可以reach或超过end 点，就把dp[i] 设为true)
            if(dp[j] && j + nums[j] >= i){
                dp[i] = true;
                break;
            }
        }
    }
    return dp[n - 1];
}
```
