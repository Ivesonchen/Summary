# Find Minimum In Rotated Sorted Array

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

Suppose a sorted array of distinct values was rotated between 1 and n times. Given the rotated array nums, return the minimum element in O(log n) time.

```text
Example: nums = [4,5,6,7,0,1,2] -> 0

思路：和 nums[right] 比较（不是 nums[left]，那样处理不了未旋转的情况）。
若 nums[mid] > nums[right]，说明最小值一定在 mid 右边，left = mid + 1；
```

否则最小值在 mid 或它左边，right = mid。 循环条件用 left < right，收敛时 left == right 就是答案。

Time  O(log n) - the search range halves every iteration. Space O(1)

## Solution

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
