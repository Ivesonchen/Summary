# Rotate Array

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an integer array nums, rotate the array to the right by k steps,
where k is non-negative. Do it in place with O(1) extra space.

Example: nums = [1,2,3,4,5,6,7], k = 3 -> [5,6,7,1,2,3,4]

## 推荐算法

**三次原地翻转，把末尾 k 个数移到开头**

先除去转满整圈的步数。把原数组看成前段 A 和长为 k 的尾段 B，右移的目标是 B 接 A。整体翻转能交换两段的位置，但每段内部也倒过来了，再分别翻转两段就能恢复段内顺序。

时间 O(n)，额外空间 O(1)。翻转时只交换区间两端的数。

## 伪代码

```text
若数组为空，直接结束
k ← 右移步数对数组长度取余
若 k 为 0，原数组不变，直接结束
翻转整个数组
翻转开头的 k 项
翻转剩下的 n − k 项，右移完成
```

## Solution

```java
class Solution {
    public void rotate(int[] nums, int k) {
        if (nums.length == 0) return;
        k %= nums.length;
        if (k == 0) return;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int x = nums[left];
            nums[left++] = nums[right];
            nums[right--] = x;
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：三次翻转。
  1. 整体翻转           [7,6,5,4,3,2,1]
  2. 翻转前 k 个        [5,6,7,4,3,2,1]
  3. 翻转后 n-k 个      [5,6,7,1,2,3,4]
k 可能大于 n，先对 n 取模。

Time  O(n) - each element is touched a constant number of times.
Space O(1) - in-place swaps only.

### 原始代码（仅供对照）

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
