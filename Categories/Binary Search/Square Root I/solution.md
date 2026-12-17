# Square Root I

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

Given an integer number n, find its integer square root.

**Assumption**

- n is guaranteed to be >= 0.

**Example**

- Input: 18, Return: 4

- Input: 4, Return: 2

## 推荐算法

**二分找平方不超过 x 的最大整数**

非负整数的平方随底数递增。平方不超过 x 时中点仍可能是答案，因此用偏右的中点，即使只剩相邻两个数，左界也能前进。用 long 计算中点和平方，0 与 1 无需单独处理。

时间 O(log(x + 1))，额外空间 O(1)。

## 伪代码

```text
把候选整数限制在 [0, x]
当候选不止一个时：
	用长整数计算向上取整的中点 m
	若 m² ≤ x，把左界提高到 m
	否则把右界降低到 m − 1
返回剩下的整数，即向下取整的平方根
```

## Solution

```java
class Solution {
	public int sqrt(int x) {
		long lo = 0, hi = x;
		while (lo < hi) {
			long mid = lo + (hi - lo + 1) / 2;
			if (mid * mid <= x) lo = mid;
			else hi = mid - 1;
		}
		return (int) lo;
	}
}
```

## 原有笔记与解法

### 原始笔记

判断条件是 mid 的 平方 小于或等于 target 但是 mid + 1 的平方 大于 target

### 原始代码（仅供对照）

```java
public class Solution {
    public int sqrt(int x) {
      // Write your solution here
      if(x == 0) return 0;
      if(x == 1) return 1;
  
      int left = 0, right = x;
  
      while(left <= right){
        int mid = left + (right - left) / 2;
  
        if(mid > x / mid){
          right = mid - 1;
        } else {
          if((mid + 1) > x / (mid + 1)) return mid;
          left = mid + 1;
        }
      }
  
      return 0;
    }
  }
```
