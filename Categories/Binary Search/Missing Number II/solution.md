# Missing Number II

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

Given an integer array of size N - 1 sorted by ascending order, containing all the numbers from 1 to N except one, find the missing number.

**Assumptions**

- The given array is not null, and N >= 1

**Examples**

```text
A = {1, 2, 4}, the missing number is 3
A = {1, 2, 3}, the missing number is 4
A = {}, the missing number is 1
```

## 推荐算法

**二分找下标和值第一次不再对应的位置**

数字本应从 1 连续排到 N。缺口之前下标 i 对应 i + 1，缺口之后对应 i + 2。找到第一个错位下标再加 1 就是缺失值。若始终没有错位，缺的就是 N。

时间 O(log N)，额外空间 O(1)。

## 伪代码

```text
左界 ← 0，右界 ← 数组长度，允许缺口在末尾
当两界未重合时，检查中点 m：
	若该处的数仍等于 m + 1，缺口在后面，左界移到 m + 1
	否则缺口不晚于 m，右界移到 m
返回左界 + 1，空数组时得到 1
```

## Solution

```java
class Solution {
	public int missing(int[] array) {
		int left = 0, right = array.length;
		while (left < right) {
			int mid = left + (right - left) / 2;
			if (array[mid] == mid + 1) left = mid + 1;
			else right = mid;
		}
		return left + 1;
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int missing(int[] array) {
      // Write your solution here
      int left = 0, right = array.length - 1;
  
      while(left <= right){
        int mid = left + (right - left) / 2;
  
        if(array[mid] - 1 == mid){
          left = mid + 1;
        } else {
          right = mid - 1;
        }
      }
  
      return left + 1;
    }
  }
```
