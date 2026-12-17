# Last Occurrence

| Field | Value |
| --- | --- |
| Category | Binary Search |
| Group | 1 - Basic |

## Problem

Given a target integer T and an integer array A sorted in ascending order, find the index of the last occurrence of T in A or return -1 if there is no such index.

**Assumptions**

- There can be duplicate elements in the array.

**Examples**

```text
A = {1, 2, 3}, T = 2, return 1
A = {1, 2, 3}, T = 4, return -1
A = {1, 2, 2, 2, 3}, T = 2, return 3
```

**Corner Cases**

- What if A is null or A is array of zero length? We should return -1 in this case.

## 推荐算法

**越过所有相等的数，再回退一位**

最后一个目标值紧挨着第一个严格大于目标的数。二分时连同相等的中点一起跳过。即使没有更大的数，分界也只是数组长度，往前一位就能检查末元素。

时间 O(log(n + 1))，额外空间 O(1)。

## 伪代码

```text
数组为 null 或为空时返回 -1
令左界为 0，右界为数组长度
当两界尚未重合时，检查中点：
	若中点值 ≤ 目标，跳过截至中点的部分，左界移到中点后一位
	若中点值 > 目标，右界移到中点
候选下标 ← 分界位置 − 1
若候选下标非负且该值等于目标，返回候选下标，否则返回 -1
```

## Solution

```java
class Solution {
	public int lastOccur(int[] array, int target) {
		if (array == null || array.length == 0) return -1;
		int left = 0, right = array.length;
		while (left < right) {
			int mid = left + (right - left) / 2;
			if (array[mid] <= target) left = mid + 1;
			else right = mid;
		}
		int last = left - 1;
		return last >= 0 && array[last] == target ? last : -1;
	}
}
```

## 原有笔记与解法

### 原始笔记

why use left < right - 1  因为 我们在left right变化的时候 并没有+1, 所以要在相邻的时候就 break， 而不是交叉越过的时候break

### 原始代码（仅供对照）

```java
public class Solution {
    public int lastOccur(int[] array, int target) {
      // Write your solution here
      if(array == null || array.length == 0) return -1;
  
      int left = 0, right = array.length - 1;
  
      while(left < right - 1){ // if right get left neighbors, then terminate 
        int mid = (left + right) / 2;
        if(array[mid] == target){
          left = mid;               // 要往右找
        } else if(array[mid] < target){
          left = mid;
        } else {
          right = mid;
        }
      }
  
      //post  先比较右边
      if(array[right] == target){
        return right;
      } else if(array[left] == target){
        return left;
      } else {
        return -1;
      }
    }
  }
```
