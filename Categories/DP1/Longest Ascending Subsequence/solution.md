# Longest Ascending Subsequence

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 1 - Basic |

## Problem

```text
Given an array A[0]...A[n-1] of integers, find out the length of the longest ascending subsequence.
```

**Assumptions**

- A is not null

**Examples**

```text
Input: A = {5, 2, 6, 3, 4, 7, 5}
```

- Output: 4

```text
Because [2, 3, 4, 5] is the longest ascending subsequence.
```

## 推荐算法

**为每种长度保留最小末尾，用二分查找更新**

从左到右读数，`tails[p]` 记录已读部分中长度为 `p+1` 的严格递增子序列的最小末尾。同样长时，末尾越小就越容易接上后面的数。这些末尾严格递增。找到首个不小于 x 的位置 p，前 p 项的末尾都小于 x，所以 x 能接出长度 `p+1`，却不能接出更长的序列。相等时替换，不增加长度。

时间 O(n log n)，额外空间 O(n)。

## 伪代码

```text
最小末尾表起初为空，有效长度为 0
按原下标顺序取出每个数 x：
    在表的有效区间内二分查找第一个 ≥ x 的位置 p
    如果没找到，把 x 追加到末尾，有效长度加一
    否则用 x 替换位置 p 的值
返回有效长度
```

## Solution

```java
class Solution {
	public int longest(int[] array) {
		int[] tails = new int[array.length];
		int size = 0;
		for (int x : array) {
			int left = 0, right = size;
			while (left < right) {
				int mid = left + (right - left) / 2;
				if (tails[mid] < x) left = mid + 1;
				else right = mid;
			}
			tails[left] = x;
			if (left == size) size++;
		}
		return size;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
对于每个i， 往前查找 对于 dp[j] < dp[i]   dp[i] = Math.max(dp[i], dp[j] + 1);
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int longest(int[] array) {
      // Write your solution here
      if(array == null || array.length == 0) return 0;
  
      int[] dp = new int[array.length];
      int res = 1;
  
      for(int i = 0; i < array.length; i++){
        dp[i] = 1;
        for(int j = i; j >= 0; j--){
          if(array[j] < array[i]){
            dp[i] = Math.max(dp[i], dp[j] + 1);
          }
        }
        res = Math.max(res, dp[i]);
      }
      return res;
    }
}

public int longest(int[] array) {
    if (array.length == 0) {
      return 0;
    }
    int[] dp = new int[array.length];
    int max = 1;
    for (int i = 0; i < dp.length; i++) {
      dp[i] = 1;
      for (int j = 0; j < i; j++) {
        if (array[j] < array[i]) {
          dp[i] = Math.max(dp[i], dp[j] + 1);
        }
      }
      max = Math.max(max, dp[i]);
    }
    return max;
  }
```
