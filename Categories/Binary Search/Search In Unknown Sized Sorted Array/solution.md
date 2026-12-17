# Search In Unknown Sized Sorted Array

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

Given a integer dictionary A of unknown size, where the numbers in the dictionary are sorted in ascending order, determine if a given target integer T is in the dictionary. Return the index of T in A, return -1 if T is not in A.

**Assumptions**

- dictionary A is not null dictionary.get(i) will return null(Java)/INT_MIN(C++)/None(Python) if index i is out of bounds

**Examples**

```text
A = {1, 2, 5, 9, ......}, T = 5, return 2
A = {1, 2, 5, 9, 12, ......}, T = 7, return -1
```

## 推荐算法

**倍增探测右界，再把越界位置当作正无穷二分**

读到 null 只说明探测点越界，前面仍可能有目标。先倍增下标，直到越界或读到不小于目标的值。再在已圈定的范围内找第一个不小于目标的位置。用 long 翻倍并限制在 int 最大下标内，防止溢出后访问负下标。

设 p 为插入点（目标大于所有数时为字典长度）。若一次读取耗时 O(1)，时间 O(log(p + 2))，额外空间 O(1)。

## 伪代码

```text
左界 ← 0，右界 ← 1
只要右界可读且对应的数小于目标：
	若已到 int 最大下标，返回 -1
	左界移到右界之后，右界翻倍但不超过 int 最大下标
当左界小于右界时，读取中点：
	若越界或读到的数 ≥ 目标，右界收至中点
	否则左界移到中点后一位
若最后位置可读且值等于目标，返回该下标，否则返回 -1
```

## Solution

```java
interface Dictionary {
	Integer get(int index);
}

class Solution {
	public int search(Dictionary dict, int target) {
		int left = 0, right = 1;
		while (true) {
			Integer value = dict.get(right);
			if (value == null || value >= target) break;
			if (right == Integer.MAX_VALUE) return -1;
			left = right + 1;
			right = (int) Math.min(2L * right, Integer.MAX_VALUE);
		}

		while (left < right) {
			int mid = left + (right - left) / 2;
			Integer value = dict.get(mid);
			if (value == null || value >= target) right = mid;
			else left = mid + 1;
		}
		Integer value = dict.get(left);
		return value != null && value == target ? left : -1;
	}
}
```

## 原有笔记与解法

### 原始笔记

注意 out of bound 的处理

### 原始代码（仅供对照）

```java
public class Solution {
    public int search(Dictionary dict, int target) {
      // Write your solution here
      int slow = 0, fast = 1;
      while(dict.get(fast) != null && dict.get(fast) < target){
        slow = fast;
        fast = 2 * fast;
      }
      // if(dict.get(fast) == null) return -1;
      return bs(dict, slow, fast, target);
    }
  
    private int bs(Dictionary dict, int left, int right, int target){
      while(left <= right){
        int mid = left + (right - left) / 2;
  
        if(dict.get(mid) != null && dict.get(mid) == target){
          return mid;
        } else if (dict.get(mid) != null && dict.get(mid) < target){
          left = mid + 1;
        } else {
          right = mid - 1;
        }
      }
      return -1;
    }
  }
```
