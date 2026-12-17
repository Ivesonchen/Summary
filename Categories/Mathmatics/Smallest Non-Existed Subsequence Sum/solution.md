# Smallest Non-Existed Subsequence Sum

| Field | Value |
| --- | --- |
| Category | Mathmatics |
| Group | 3 - Hard |

## Problem

Given a sorted array of positive numbers in ascending order, find the smallest positive integer value that cannot be represented as sum of elements of any sub-sequence of the input array.

**Assumptions**

- The given array is not null.

**Examples**

```text
array = {1, 3, 6, 10, 11, 15}, result is 2
array = {1, 1, 1, 1}, result is 5
```

## 推荐算法

**维护从 0 开始连续可凑出的区间**

设目前能凑出 0 到 r − 1。若下一个正数 x 不超过 r，把它加到原来每个和上，就能再覆盖 x 到 x + r − 1，两段之间没有缺口。若 x 大于 r，后面的数只会更大，任何选法都凑不出 r。

时间 O(n)，额外空间 O(1)。用 long 保存首个缺口，避免连续可达的范围超出 int。

## 伪代码

```text
首个缺口 r ← 1，空子序列能凑出 0
按升序依次读取每个正数 x：
	若 x > r，停止扫描，后续元素也填不上这个缺口
	否则把连续可达范围向右扩展 x，令 r ← r + x
返回长整数 r，原 int 接口在超出范围时报告溢出
```

## Solution

```java
class Solution {
	public int firstMissing(int[] array) {
		return Math.toIntExact(firstMissingExact(array));
	}

	public long firstMissingExact(int[] array) {
		long gap = 1;
		for (int x : array) {
			if (x > gap) break;
			gap += x;
		}
		return gap;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int firstMissing(int[] array) {
      // Write your solution here
      int n = array.length;
      int res = 1; // Initialize result   
  
      // Traverse the array and increment 'res' if arr[i] is 
      // smaller than or equal to 'res'. 
      for (int i = 0; i < n && array[i] <= res; i++) 
          res = res + array[i]; 
  
      return res; 
    }
  }
```
