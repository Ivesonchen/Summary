# Longest Consecutive 1s

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 1 - Basic |

## Problem

Given an array containing only 0s and 1s, find the length of the longest subarray of consecutive 1s.

**Assumptions**

- The given array is not null

**Examples**

```text
{0, 1, 0, 1, 1, 1, 0}, the longest consecutive 1s is 3.
```

## 推荐算法

**遇到 1 累计长度，遇到 0 重新计数**

计数器表示已读前缀末尾连续 1 的个数，空前缀对应 0。读到 0 时，没有全为 1 的非空段能在这里结束。每读到一个 1 就比较一次最长长度，这样最后一段即使没有后续的 0 也能计入。

时间 O(n)，额外空间 O(1)。

## 伪代码

```text
连续个数和最多个数都从 0 开始
依次读取数组中的每一位：
    若为 0，连续个数归零
    若为 1：
        连续个数加一
        如果超过已有纪录，更新最多个数
返回最多个数
```

## Solution

```java
class Solution {
	public int longest(int[] array) {
		int run = 0, best = 0;
		for (int bit : array) {
			if (bit == 0) {
				run = 0;
			} else {
				run++;
				best = Math.max(best, run);
			}
		}
		return best;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int longest(int[] array) {
      // Write your solution here
      int res = 0;
      int count = 0;
  
      for(int num : array){
        if(num == 1) count += 1;
        else {
          count = 0;
        }
  
        res = Math.max(res, count);
      }
  
      return res;
    }
}
```
