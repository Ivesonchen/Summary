# Median of Two Sorted Arrays

| Field | Value |
| --- | --- |
| Category | Binary Search |

## Problem

Given two sorted arrays nums1 and nums2 of size m and n, return the median of the two sorted arrays combined. The overall run time complexity should be O(log(m + n)).

```text
Example: nums1 = [1,3], nums2 = [2]   -> 2.0
         nums1 = [1,2], nums2 = [3,4] -> 2.5
```

思路：在较短的数组上二分"切一刀"的位置。 设总长 total，左半部分要恰好放 (total + 1) / 2 个元素。 在 nums1 上取 cut1 个，则 nums2 上取 cut2 = half - cut1 个。 正确的切法必须满足：left1 <= right2 且 left2 <= right1 （左半的每个数都不大于右半的每个数）。 越界的位置用 -infinity / +infinity 兜底，省掉大量边界特判。

Time  O(log(min(m, n))) Space O(1)

## Solution

```java
public class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Always binary search on the shorter array so cut2 never goes out of range.
        if (nums1.length > nums2.length) {
            int[] swap = nums1;
            nums1 = nums2;
            nums2 = swap;
        }

        int shortLength = nums1.length;
        int longLength = nums2.length;
        int totalLength = shortLength + longLength;
        int halfLength = (totalLength + 1) / 2;

        int low = 0;
        int high = shortLength;

        while (low <= high) {
            int cut1 = low + (high - low) / 2;
            int cut2 = halfLength - cut1;

            int leftMax1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
            int rightMin1 = (cut1 == shortLength) ? Integer.MAX_VALUE : nums1[cut1];
            int leftMax2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
            int rightMin2 = (cut2 == longLength) ? Integer.MAX_VALUE : nums2[cut2];

            if (leftMax1 <= rightMin2 && leftMax2 <= rightMin1) {
                if (totalLength % 2 == 1) {
                    return Math.max(leftMax1, leftMax2);
                }
                return (Math.max(leftMax1, leftMax2) + Math.min(rightMin1, rightMin2)) / 2.0;
            }

            if (leftMax1 > rightMin2) {
                high = cut1 - 1;   // took too many from nums1
            } else {
                low = cut1 + 1;    // took too few from nums1
            }
        }

        return 0.0;
    }
}
```
