# Find Peak Element

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

A peak element is strictly greater than its neighbours. Given an integer array

```text
nums where nums[i] != nums[i + 1] for all valid i, return the index of any peak.
Assume nums[-1] = nums[n] = -infinity. Must run in O(log n).

Example: nums = [1,2,1,3,5,6,4] -> 5 (or 1)
```

## 推荐算法

**比较中点和右邻，保留至少含一个峰的半边**

相邻值不同。若从中点向右上升，接下来要么转为下降形成峰，要么一直升到右端，端点外的负无穷也能让它成为峰。向右下降时同理，左半边连同中点至少有一个峰。题目只要任意一个峰的下标。

时间 O(log n)，额外空间 O(1)。

## 伪代码

```text
空数组没有峰，返回 -1
先把首尾下标都列入候选范围
当范围内还有至少两个数时，取偏左中点 m：
	若 m 处小于右邻，把左端移到 m + 1
	否则把右端移到 m，保留可能的峰顶
返回最后剩下的下标
```

## Solution

```java
class Solution {
	public int findPeakElement(int[] nums) {
		if (nums.length == 0) return -1;
		int left = 0, right = nums.length - 1;
		while (left < right) {
			int mid = left + (right - left) / 2;
			if (nums[mid] < nums[mid + 1]) left = mid + 1;
			else right = mid;
		}
		return left;
	}
}
```

## 原有笔记与解法

### 原始笔记

思路：虽然数组无序，但"上坡必有峰"这个性质让二分成立。

```text
比较 nums[mid] 和 nums[mid + 1]：
  若 nums[mid] < nums[mid + 1]，右边在上坡，峰一定在右半边 -> left = mid + 1
  否则处于下坡（或 mid 本身就是峰），峰在 mid 或左边 -> right = mid
```

每次都能保证保留的半边内部至少存在一个峰，所以不会丢解。

Time  O(log n) Space O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < nums[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }
}
```
