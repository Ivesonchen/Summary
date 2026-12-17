# Find Minimum In Rotated Sorted Array

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

Suppose a sorted array of distinct values was rotated between 1 and n times. Given the rotated array nums, return the minimum element in O(log n) time.

```text
Example: nums = [4,5,6,7,0,1,2] -> 0
```

## 推荐算法

**用右端值判断最小值在哪一段**

若中点比右端大，从中点到右端一定发生过一次下降，最小值在中点右侧。否则这段严格递增，中点本身也可能最小，不能把它排除。整个数组未发生偏移时这个判断仍然成立。

时间 O(log n)，额外空间 O(1)。

## 伪代码

```text
令闭区间覆盖整个非空数组
当区间里不止一个数时，取偏左中点：
	若中点值大于右端值，把左端移到中点后一位
	否则把右端移到中点，保留它
返回最后一个位置上的数值
```

## Solution

```java
class Solution {
	public int findMin(int[] nums) {
		int lo = 0, hi = nums.length - 1;
		while (lo < hi) {
			int mid = lo + (hi - lo) / 2;
			if (nums[mid] > nums[hi]) lo = mid + 1;
			else hi = mid;
		}
		return nums[lo];
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
思路：和 nums[right] 比较（不是 nums[left]，那样处理不了未旋转的情况）。
若 nums[mid] > nums[right]，说明最小值一定在 mid 右边，left = mid + 1；
```

否则最小值在 mid 或它左边，right = mid。 循环条件用 left < right，收敛时 left == right 就是答案。

Time  O(log n) - the search range halves every iteration. Space O(1)

### 原始代码（仅供对照）

```java
public class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return nums[left];
    }
}
```
