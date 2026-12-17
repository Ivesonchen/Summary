# K Closest In Sorted Array

| Field | Value |
| --- | --- |
| Category | Binary Search |
| Group | 1 - Basic |

## Problem

Given a target integer T, a non-negative integer K and an integer array A sorted in ascending order, find the K closest numbers to T in A. If there is a tie, the smaller elements are always preferred.

**Assumptions**

- A is not null
- K is guranteed to be >= 0 and K is guranteed to be <= A.length
- Return

- A size K integer array containing the K closest numbers(not indices) in A, sorted in ascending order by the difference between the number and T.

**Examples**

```text
A = {1, 2, 3}, T = 2, K = 3, return {2, 1, 3} or {2, 3, 1}
A = {1, 4, 6, 8}, T = 3, K = 3, return {4, 1, 6}
```

## 推荐算法

**二分找到分界，再用双指针按距离合并**

从第一个不小于目标的位置向两边走，每一侧的距离都不会减小。因此每次只需在两侧尚未取出的最近值中选一个。按题意，等距时取较小的左值，输出的是数值而非下标。

时间 O(log(n + 1) + k)，除返回数组 O(k) 外，额外空间 O(1)。

## 伪代码

```text
在 0 到 n 中二分找第一个值 ≥ 目标的位置 p，若不存在则 p = n
	两界未重合时，若中点值 < 目标，跳到中点右边继续找
	否则保留中点作为右界
左指针指向 p − 1，右指针指向 p
重复 k 次，用长整数计算距离：
	若右边已取完，或左边还有数且距离不大于右边，写入左值并左移
	否则写入右值并右移
按写入顺序返回这 k 个数
```

## Solution

```java
class Solution {
	public int[] kClosest(int[] array, int target, int k) {
		int lo = 0, hi = array.length;
		while (lo < hi) {
			int mid = lo + (hi - lo) / 2;
			if (array[mid] < target) lo = mid + 1;
			else hi = mid;
		}

		int left = lo - 1, right = lo;
		int[] result = new int[k];
		for (int i = 0; i < k; i++) {
			if (right == array.length || (left >= 0
					&& (long) target - array[left] <= (long) array[right] - target)) {
				result[i] = array[left--];
			} else {
				result[i] = array[right++];
			}
		}
		return result;
	}
}
```

## 原有笔记与解法

### 原始笔记

O(Logn + k)

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] kClosest(int[] array, int target, int k) {
      // Write your solution here
      if (array == null || array.length == 0) {
        return array;
      }
      int[] result = new int[k];
      int n = array.length;
      int left = 0;
      int right = array.length - 1;
      // Narrow down the search range to the two elements that are closest
      // to the target
      while (left + 1 < right) {
        int mid = left + (right - left) / 2;
        if (array[mid] < target) {
          left = mid;                         // 因为我们要找的是两个边界 所以并不能排除 mid 位置这个挡板
        } else {
          right = mid;
        }
      }
      // 此时左右两个指针应该是相邻的

      // 这个往外增长的逻辑 很有套路
      // Go to both directions from the "center"
      int i = 0;
      while (i < k && left >= 0 && right < n) {
        if (Math.abs(array[left] - target) <= Math.abs(array[right] - target)) {
          result[i++] = array[left--];
        } else {
          result[i++] = array[right++];
        }
      }
      while (i < k && left >= 0) {
        result[i++] = array[left--];
      }
      while (i < k && right < n) {
        result[i++] = array[right++];
      }
      return result;
    }
  }
```
