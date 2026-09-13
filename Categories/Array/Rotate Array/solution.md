# Rotate Array

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an integer array nums, rotate the array to the right by k steps,
where k is non-negative. Do it in place with O(1) extra space.

Example: nums = [1,2,3,4,5,6,7], k = 3 -> [5,6,7,1,2,3,4]

思路：三次翻转。
  1. 整体翻转           [7,6,5,4,3,2,1]
  2. 翻转前 k 个        [5,6,7,4,3,2,1]
  3. 翻转后 n-k 个      [5,6,7,1,2,3,4]
k 可能大于 n，先对 n 取模。

Time  O(n) - each element is touched a constant number of times.
Space O(1) - in-place swaps only.

## Solution

```java
public class Solution {
    public void rotate(int[] nums, int k) {
        int length = nums.length;
        if (length == 0) {
            return;
        }
        int shift = k % length;
        if (shift == 0) {
            return;
        }

        // Reverse the whole array.
        int left = 0;
        int right = length - 1;
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }

        // Reverse the first `shift` elements.
        left = 0;
        right = shift - 1;
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }

        // Reverse the remaining elements.
        left = shift;
        right = length - 1;
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
}
```
