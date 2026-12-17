# Single Element in a Sorted Array

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

You are given a sorted array consisting of only integers where every element appears exactly twice, except for one element which appears exactly once.

Return the single element that appears only once.

Your solution must run in O(log n) time and O(1) space.

```text
Input: nums = [1,1,2,3,3,4,4,8,8]
```

Output: 2

```text
Input: nums = [3,3,7,7,10,11,11]
```

Output: 10

## 推荐算法

**把中点对齐到偶数下标，二分找第一组错位的数**

单独出现的数之前，每对相同元素都从偶数下标开始。越过这个数后，每对都从奇数下标开始。只需检查偶数下标和它的右邻是否成对，不必把整个数组异或一遍。

时间 O(log n)，额外空间 O(1)。

## 伪代码

```text
用首、尾下标圈定单个元素的位置，两个下标都是偶数
当区间中还剩多个数时：
	取中点，若下标为奇数就向左移一位，记为 m
	若 m 与 m + 1 两处相同，从 m + 2 开始找
	否则单个元素在 m 或其左侧，把右界收至 m
返回两界重合处的数
```

## Solution

```java
class Solution {
	public int singleNonDuplicate(int[] nums) {
		int left = 0, right = nums.length - 1;
		while (left < right) {
			int mid = left + (right - left) / 2;
			if (mid % 2 == 1) mid--;
			if (nums[mid] == nums[mid + 1]) left = mid + 2;
			else right = mid;
		}
		return nums[left];
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
	public int singleNonDuplicate(int[] nums) {
		int lo = 0;
		int hi = nums.length - 1;
		while(lo < hi){
			int mid = lo + (hi - lo)/2;
						   
			if(mid % 2 == 0){
				// mid is even
				if(nums[mid] == nums[mid + 1]){
					lo = mid + 2;
				}else{
					hi = mid;
				}
			}else{
				// mid is odd
				if(nums[mid] == nums[mid - 1]){
					lo = mid + 1;
				}else{
					hi = mid;
				}
			}

		}
		return nums[lo];
	}
}
```
