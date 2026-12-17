# Classical Binary Search

| Field | Value |
| --- | --- |
| Category | Binary Search |
| Group | 1 - Basic |

## Problem

```text
Given a target integer T and an integer array A sorted in ascending order, find the index i such that A[i] == T or return -1 if there is no such index.
```

**Assumptions**

```text
There can be duplicate elements in the array, and you can return any of the indices i such that A[i] == T.
```

**Examples**

```text
A = {1, 2, 3, 4, 5}, T = 3, return 2
A = {1, 2, 3, 4, 5}, T = 6, return -1
A = {1, 2, 2, 2, 3, 4}, T = 2, return 1 or 2 or 3
```

**Corner Cases**

- What if A is null or A is of zero length? We should return -1 in this case.

## 推荐算法

**在闭区间内二分查找任意匹配位置**

数组有序，中点值偏小时，中点和它左边的数都不可能命中。偏大时同理排除右半边。重复值只需找到一个，所以相等就返回，不必继续找边界。

时间 O(log(n + 1))，额外空间 O(1)。

## 伪代码

```text
若数组为 null 或长度为 0，返回 -1
把左右端点放在首、尾下标
只要左端不超过右端，就检查区间中点：
	若中点值等于目标，返回中点下标
	若中点值较小，左端移到中点后一位
	否则右端移到中点前一位
区间为空，返回 -1
```

## Solution

```java
class Solution {
	public int binarySearch(int[] array, int target) {
		if (array == null || array.length == 0) return -1;
		int left = 0, right = array.length - 1;
		while (left <= right) {
			int mid = left + (right - left) / 2;
			if (array[mid] == target) return mid;
			if (array[mid] < target) left = mid + 1;
			else right = mid - 1;
		}
		return -1;
	}
}
```

## 原有笔记与解法

### 原始笔记

Tao-Lu  <=

### 原始代码（仅供对照）

```java
public class Solution {
    public int binarySearch(int[] array, int target) {
      // Write your solution here
      if(array == null || array.length == 0) return -1;
  
      int left = 0;
      int right = array.length - 1;
  
      while(left <= right){
        int mid = (left + right) / 2; // probably cause Integer overflow
    //  int mid = left + (right - left) / 2
        if(array[mid] == target){
          return mid;
        } else if(array[mid] < target){
          left = mid + 1;
        } else {
          right = mid - 1;
        }
      }
  
      return -1;
    }
}
```
