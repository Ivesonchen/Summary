# Find Local Minimum

| Field | Value |
| --- | --- |
| Category | Binary Search |
| Group | 2 - Medium |

## Problem

Given an unsorted integer array, return the local minimum's index.

```text
An element at index i is defined as local minimum when it is smaller than all its possible two neighbors a[i - 1] and a[i + 1]

(you can think a[-1] = +infinite, and a[a.length] = +infinite)
```

**Assumptions**

- The given array is not null or empty.
- There are no duplicate elements in the array.
- There is always one and only one result for each case.

## 推荐算法

**二分时朝较低的邻居移动，寻找谷底**

中点比右邻低时，向左走到第一次上升前就能找到谷底。若一直下降，首元素因左侧视作正无穷也符合条件。中点比右邻高时，右边同样存在谷底。每次保留较低的一侧就不会丢掉唯一的局部最小值。

时间 O(log n)，额外空间 O(1)。

## 伪代码

```text
从非空数组的首尾下标开始
只要两个下标不同，就比较中点 m 和 m + 1：
	若中点较低，在左端到 m 之间继续找，包含 m
	否则在 m + 1 到右端之间继续找
返回左右下标重合处的下标，而不是该处的值
```

## Solution

```java
class Solution {
	public int localMinimum(int[] array) {
		int lo = 0, hi = array.length - 1;
		while (lo < hi) {
			int mid = lo + (hi - lo) / 2;
			if (array[mid] < array[mid + 1]) hi = mid;
			else lo = mid + 1;
		}
		return lo;
	}
}
```

## 原有笔记与解法

### 原始笔记

Lets say you have a mid number at index x, nums[x]
if (num[x+1] > nums[x]), that means a peak element HAS to exist on the right half of that array, because (since every number is unique)
1. the numbers keep increasing on the right side, and the peak will be the last element.
2. the numbers stop increasing and there is a 'dip', or there exists somewhere a number such that nums[y] < nums[y-1], which means number[x] is a peak element.

This same logic can be applied to the left hand side (nums[x] < nums[x-1]).

### 原始代码（仅供对照）

```java
public class Solution {
    public int localMinimum(int[] array) {
      // Write your solution here
      int len = array.length;
      int left = 0;
      int right = len - 1;
  
      while(left < right){
        int mid1 = left + (right - left) / 2;
        int mid2 = mid1 + 1;
        if(array[mid1] < array[mid2]) 
          right = mid1;
        else
          left = mid2;
      }
  
      return left;
    }
  }
```
