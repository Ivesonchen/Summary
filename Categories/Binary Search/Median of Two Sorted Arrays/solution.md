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

## 推荐算法

**在短数组上二分切分点，让两段前缀合起来正好占左半边**

左半边放总数的一半，奇数时多放一个。短数组取多少个，长数组就补足剩余个数。各数组内部已有序，只需交叉检查两个左端最大值是否都不超过对面的右端最小值。分对后，中间的数就紧挨着切分点。

两数组长度为 m、n，时间 O(log(min(m, n) + 2))，额外空间 O(1)。

## 伪代码

```text
将较短数组记作 A，较长数组记作 B；两个都为空则报告中位数未定义
左半所需个数 ← 总长度除以 2 后向上取整
在 0 到 A 的长度之间二分 A 贡献的个数 i：
	j ← 左半所需个数 − i
	读取两边各自的左末值和右首值，空左侧用负无穷，空右侧用正无穷
	若 A 的左末值大于 B 的右首值，减少 i
	否则若 B 的左末值大于 A 的右首值，增加 i
	否则切分正确：
		总长度为奇数时，返回较大的左末值
		总长度为偶数时，把较大的左末值与较小的右首值用长整数相加，再除以 2.0 返回
```

## Solution

```java
class Solution {
	public double findMedianSortedArrays(int[] nums1, int[] nums2) {
		int[] a = nums1.length <= nums2.length ? nums1 : nums2;
		int[] b = nums1.length <= nums2.length ? nums2 : nums1;
		long total = (long) a.length + b.length;
		if (total == 0) throw new IllegalArgumentException("No median for empty input");
		int half = (int) ((total + 1) / 2);
		int low = 0, high = a.length;
		while (low <= high) {
			int i = low + (high - low) / 2;
			int j = half - i;
			long leftA = i == 0 ? Long.MIN_VALUE : a[i - 1];
			long leftB = j == 0 ? Long.MIN_VALUE : b[j - 1];
			long rightA = i == a.length ? Long.MAX_VALUE : a[i];
			long rightB = j == b.length ? Long.MAX_VALUE : b[j];
			if (leftA > rightB) {
				high = i - 1;
			} else if (leftB > rightA) {
				low = i + 1;
			} else {
				long leftMax = Math.max(leftA, leftB);
				if (total % 2 == 1) return leftMax;
				return (leftMax + Math.min(rightA, rightB)) / 2.0;
			}
		}
		throw new IllegalArgumentException("Expected sorted arrays");
	}
}
```

## 原有笔记与解法

### 原始笔记

思路：在较短的数组上二分"切一刀"的位置。 设总长 total，左半部分要恰好放 (total + 1) / 2 个元素。 在 nums1 上取 cut1 个，则 nums2 上取 cut2 = half - cut1 个。 正确的切法必须满足：left1 <= right2 且 left2 <= right1 （左半的每个数都不大于右半的每个数）。 越界的位置用 -infinity / +infinity 兜底，省掉大量边界特判。

Time  O(log(min(m, n))) Space O(1)

### 原始代码（仅供对照）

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
