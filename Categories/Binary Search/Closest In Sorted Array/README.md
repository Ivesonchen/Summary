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

## Approach

相当于是 左右两点相邻的时候 就要弹出循环

BS + post processing

## Solution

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
