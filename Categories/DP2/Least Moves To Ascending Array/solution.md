# Least Moves To Ascending Array

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 4 - Advanced |

## Problem

Given an integer array, what is the minimum number of operations to convert it to an ascending array.

One operation you can move one element of the array to another position.

**Examples**

```text
{1, 3, 2, 4}, the least moves needed is 1, move 2 to the middle of 1 and 3.
```

## 推荐算法

**保留最长递增子序列，只移动其余元素**

移动一个元素不会改变其他元素之间的相对顺序，所以从未移动的元素必定组成递增子序列。反过来，保留一条最长递增子序列，其余元素各移动一次，按大小插入对应空隙即可。最少次数就是总长度减去最多能保留的个数。沿用原解的严格升序，假设元素互异。若有重复值，单靠移动无法排成严格升序，题面未规定无解时的返回值。

时间 O(n log n)，额外空间 O(n)。

## 伪代码

```text
建立空表，按可保留的长度存对应的最小末尾
按原顺序处理每个元素 x：
    二分查找表中第一个不小于 x 的末尾
    如果存在，用 x 代替它，方便后面接上更多数
    否则在表尾加入 x，最多可保留的个数加一
返回数组长度减去表中有效项数
```

## Solution

```java
import java.util.Arrays;

class Solution {
	public int leastMoves(int[] array) {
		int[] tails = new int[array.length];
		int keep = 0;
		for (int x : array) {
			int pos = Arrays.binarySearch(tails, 0, keep, x);
			if (pos < 0) pos = -pos - 1;
			tails[pos] = x;
			if (pos == keep) keep++;
		}
		return array.length - keep;
	}
}
```

## 原有笔记与解法

### 原始笔记

思路就是 总长 减去 longest ascending subsequence

### 原始代码（仅供对照）

```java
public class Solution {
    public int leastMoves(int[] array) {
      // Write your solution here
  
      int len = array.length;
      int[] dp = new int[len];
  
      int max = 0;
  
      for(int i = 0; i < len; i++){
        for(int j = 0; j < i; j++){
          if(array[j] < array[i]){
            dp[i] = Math.max(dp[j] + 1, dp[i]);
          }
        }
  
        max = Math.max(max, dp[i]);
      }
  
      return len - max - 1;
    }
  }
```
