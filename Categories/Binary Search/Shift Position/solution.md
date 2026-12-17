# Shift Position

| Field | Value |
| --- | --- |
| Category | Binary Search |
| Group | 2 - Medium |

## Problem

Given an integer array A, A is sorted in ascending order first then shifted by an arbitrary number of positions,

```text
For Example, A = {3, 4, 5, 1, 2} (shifted left by 2 positions). Find the index of the smallest number.
```

**Assumptions**

- There are no duplicate elements in the array

**Examples**

```text
A = {3, 4, 5, 1, 2}, return 3
A = {1, 2, 3, 4, 5}, return 0
```

**Corner Cases**

- What if A is null or A is of zero length? We should return -1 in this case.

## 推荐算法

**以末元素为分界，二分查找较小一段的起点**

没有重复值时，旋转后排在最小值前面的数都大于末元素，从最小值开始的数都不大于末元素。因此第一个不大于末元素的下标就是答案。未偏移时，整段都符合条件，返回 0。

时间 O(log(n + 1))，额外空间 O(1)。

## 伪代码

```text
若数组为 null 或为空，返回 -1
记下原数组末元素，候选下标从 0 到 n − 1
当仍有多个候选时：
	若中点值大于记下的末元素，跳过中点及其左侧
	否则保留中点，把它作为新的右界
返回最小值所在的下标
```

## Solution

```java
class Solution {
	public int shiftPosition(int[] array) {
		if (array == null || array.length == 0) return -1;
		int left = 0, right = array.length - 1;
		int last = array[right];
		while (left < right) {
			int mid = left + (right - left) / 2;
			if (array[mid] > last) left = mid + 1;
			else right = mid;
		}
		return left;
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
Tao-Lu   在一个sorted 然后 shifted的 数组中找 最小值 O(Logn)
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int shiftPosition(int[] array) {
      // Write your solution here
      if(array == null || array.length == 0) return -1;
      int len = array.length;
  
      int left = 0;
      int right = len - 1;
  
      while(left < right){
        int mid = left + (right - left) / 2;
  
        if(array[mid] > array[right]) left = mid + 1;
        else right = mid;
      }
  
      return left;
    }
  }
```
