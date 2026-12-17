# Closest In Sorted Array

| Field | Value |
| --- | --- |
| Category | Binary Search |
| Group | 1 - Basic |

## Problem

```text
Given a target integer T and an integer array A sorted in ascending order, find the index i in A such that A[i] is closest to T.
```

**Assumptions**

- There can be duplicate elements in the array, and we can return any of the indices with same value.

**Examples**

```text
A = {1, 2, 3}, T = 2, return 1
A = {1, 4, 6}, T = 3, return 1
A = {1, 4, 6}, T = 5, return 1 or 2
A = {1, 3, 3, 4}, T = 2, return 0 or 1 or 2
```

**Corner Cases**

- What if A is null or A is of zero length? We should return -1 in this case.

## 推荐算法

**二分定位插入点，只比较两侧邻居的距离**

插入点左侧的数都小于目标，向左走只会更远或一样远。右侧同理。两边都有数时用 long 做减法，避免两个极端整数相减溢出。距离相同可任选，这里返回右侧下标。

时间 O(log(n + 1))，额外空间 O(1)。

## 伪代码

```text
若数组为 null 或为空，返回 -1
在 0 到 n 中找第一个不小于目标的位置 p：
	当左右界不等，若中点值偏小，左界移到中点之后
	否则把右界收到中点
若 p = 0，返回 0；若 p = n，返回 n − 1
用长整数比较目标到 p − 1 和 p 两处的距离
仅当左侧更近时返回 p − 1，否则返回 p
```

## Solution

```java
class Solution {
	public int closest(int[] array, int target) {
		if (array == null || array.length == 0) return -1;
		int left = 0, right = array.length;
		while (left < right) {
			int mid = left + (right - left) / 2;
			if (array[mid] < target) left = mid + 1;
			else right = mid;
		}
		int p = left;
		if (p == 0) return 0;
		if (p == array.length) return p - 1;
		long before = (long) target - array[p - 1];
		long after = (long) array[p] - target;
		return before < after ? p - 1 : p;
	}
}
```

## 原有笔记与解法

### 原始笔记

相当于是 左右两点相邻的时候 就要弹出循环

BS + post processing

### 原始代码（仅供对照）

```java
public class Solution {
  public int closest(int[] array, int target) {
    // Write your solution here
    if(array == null || array.length == 0) return -1;

    int left = 0;
    int right = array.length -1;

    while(left < right - 1){                  // 循环里面同时还要比较mid == target 所以区间会大一点
      int mid = left + (right - left) / 2;

      if(array[mid] == target){
        return mid;
      } else if(array[mid] < target){
        left = mid;
      } else {
        right = mid;
      }
    }

    if(Math.abs(array[left] - target) < Math.abs(array[right] - target)){
      return left;
    } else {
      return right;
    }
  }
}
```
