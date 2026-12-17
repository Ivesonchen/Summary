# First Occurrence

| Field | Value |
| --- | --- |
| Category | Binary Search |
| Group | 1 - Basic |

## Problem

Given a target integer T and an integer array A sorted in ascending order, find the index of the first occurrence of T in A or return -1 if there is no such index.

**Assumptions**

- There can be duplicate elements in the array.

**Examples**

```text
A = {1, 2, 3}, T = 2, return 1
A = {1, 2, 3}, T = 4, return -1
A = {1, 2, 2, 2, 3}, T = 2, return 1
```

**Corner Cases**

- What if A is null or A of zero length? We should return -1 in this case.

## 推荐算法

**二分找第一个不小于目标的数**

遇到相等的数时，左边还可能有相同的值。把中点保留为候选右界，继续向左找。最后还要核对这个位置，防止把比目标大的数或数组末尾之外的位置当成答案。

时间 O(log(n + 1))，额外空间 O(1)。

## 伪代码

```text
若数组为 null 或为空，返回 -1
在下标 0 到 n 之间找分界，n 表示没有这样的数
当左界小于右界时，取向下取整的中点：
	若中点值小于目标，左界移到中点后一位
	否则把右界收至中点，包括相等的情况
若左界在数组内且对应的数等于目标，返回左界
否则返回 -1
```

## Solution

```java
class Solution {
	public int firstOccur(int[] array, int target) {
		if (array == null || array.length == 0) return -1;
		int left = 0, right = array.length;
		while (left < right) {
			int mid = left + (right - left) / 2;
			if (array[mid] < target) left = mid + 1;
			else right = mid;
		}
		return left < array.length && array[left] == target ? left : -1;
	}
}
```

## 原有笔记与解法

### 原始笔记

why use left < right - 1  因为 我们在left right变化的时候 并没有+1, 所以要在相邻的时候就 break， 而不是交叉越过的时候break

### 原始代码（仅供对照）

```java
public class Solution {
    public int firstOccur(int[] array, int target) {
      // Write your solution here
      if(array == null || array.length == 0) return -1;
  
      int left = 0, right = array.length - 1;
      
      // 左右相邻的时候就弹出
      while(left < right - 1){  // if left get right neighbors, then terminate
        int mid = (left + right) / 2;
        if(array[mid] == target){
          right = mid;   // 向左查询的倾向 就算是相等了 也要向左继续找 直到推到头
        } else if(array[mid] < target){
          left = mid;
        } else {
          right = mid;
        }
      }
  
      //post  先比较左边
      if(array[left] == target){
        return left;
      } else if(array[right] == target){
        return right;
      } else {
        return -1;
      }
    }
  }

/**
 * 同理适用于 last occurence
 * int lastPossiableResult = -1;
 * 
 * while(left <= right){
 * 
 *  if(mid == target){
 *    right = mid - 1;
 *    lastPossiableResult = mid;
 *  } else {
 *    ..........
 *  }
 * }
 */
```
