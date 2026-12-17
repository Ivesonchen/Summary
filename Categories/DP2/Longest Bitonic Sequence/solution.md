# Longest Bitonic Sequence

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 1 - Basic |

## Problem

Given an array with all integers,  a sub-sequence of it is called Bitonic if it is first sorted in an ascending order, then sorted in a descending order. How can you find the length of the longest bitonic subsequence.

**Assumptions**

```text
  The given array is not null.
```

**Corner Cases**

```text
  A subsequence, sorted in increasing order is considered Bitonic with the decreasing part as empty.
  Similarly, decreasing order sequence is considered Bitonic with the increasing part as empty.
```

**Examples**

```text
  {1, 3, 2, 1, 4, 6, 1}, the longest bitonic sub sequence is {1, 3, 4, 6, 1}, length is 5.
```

## 推荐算法

**从两端分别算递增长度，再枚举峰顶**

正向扫描求以 i 结尾的最长严格递增子序列长度，反向扫描就得到从 i 开始的最长严格递减长度。每趟都按长度存最小末尾，首个不小于当前数的位置加一，才是以这个数结尾的长度，不能直接用整张表的长度。两侧只共用峰顶，合并时减一。某侧长度为 1 表示这一侧只有峰顶，因此纯升序、纯降序也合法。

两次二分扫描共用时间 O(n log n)，额外空间 O(n)。

## 伪代码

```text
计算指定方向上各位置的结尾长度：
    建一张空的最小末尾表
    按指定方向逐个访问位置 i：
        二分查找首个 ≥ array[i] 的位置 p，若不存在就取表长
        在 p 处替换或追加 array[i]，记录长度[i] ← p+1
    返回各位置的长度
上升 ← 从左到右计算的长度，下降 ← 从右到左计算的长度
答案 ← 0
对每个峰顶 i，用 上升[i] + 下降[i] − 1 更新最大答案
返回答案
```

## Solution

```java
import java.util.Arrays;

class Solution {
	public int longestBitonic(int[] array) {
		int[] up = lengths(array, false);
		int[] down = lengths(array, true);
		int best = 0;
		for (int i = 0; i < array.length; i++) {
			best = Math.max(best, up[i] + down[i] - 1);
		}
		return best;
	}

	private int[] lengths(int[] array, boolean reverse) {
		int n = array.length, size = 0;
		int[] tails = new int[n];
		int[] length = new int[n];
		for (int step = 0; step < n; step++) {
			int i = reverse ? n - 1 - step : step;
			int p = Arrays.binarySearch(tails, 0, size, array[i]);
			if (p < 0) p = -p - 1;
			tails[p] = array[i];
			if (p == size) size++;
			length[i] = p + 1;
		}
		return length;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
  This problem is a variation of standard Longest Increasing Subsequence (LIS) problem.
  Let the input array be arr[] of length n.
  We need to construct two arrays lis[] and lds[] using Dynamic Programming solution of LIS problem.
  lis[i] stores the length of the Longest Increasing subsequence ending with arr[i].
  lds[i] stores the length of the longest Decreasing subsequence starting from arr[i].
  Finally, we need to return the max value of lis[i] + lds[i] – 1 where i is from 0 to n-1.
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int longestBitonic(int[] array) {
      // Write your solution here
      int len = array.length;
      if(len == 0) return 0;
      int[] lis = new int[len];
      int[] lds = new int[len];
  
      lis[0] = 1;
      for(int i = 1; i < len; i++){
        int max = 0;
        for(int j = 0; j < i; j++){
          if(array[j] < array[i]){
            max = Math.max(max, lis[j]);
          }
        }
        lis[i] = max + 1;
      }
  
      lds[len - 1] = 1;
      for(int i = len - 2; i >= 0; i--){
        int max = 0;
        for(int j = len - 1; j > i; j--){
          if(array[i] > array[j]){
            max = Math.max(max, lds[j]);
          }
        }
        lds[i] = max + 1;
      }
  
      int res = 1;
      for(int i = 0; i < len; i++){
        res = Math.max(lis[i] + lds[i], res);
      }
  
      return res - 1;
    }
  }
```
