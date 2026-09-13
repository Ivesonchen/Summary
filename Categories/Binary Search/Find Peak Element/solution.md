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

思路：虽然数组无序，但"上坡必有峰"这个性质让二分成立。

```text
比较 nums[mid] 和 nums[mid + 1]：
  若 nums[mid] < nums[mid + 1]，右边在上坡，峰一定在右半边 -> left = mid + 1
  否则处于下坡（或 mid 本身就是峰），峰在 mid 或左边 -> right = mid
```

每次都能保证保留的半边内部至少存在一个峰，所以不会丢解。

Time  O(log n) Space O(1)

## Solution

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
