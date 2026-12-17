# Rainbow Sort I

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 3 - Hard |

## Problem

Given an array with n objects colored red, white or blue, sort them in-place so that objects of the same color are adjacent, with the colors in the order red, white and blue. Here, we will use the integers 0, 1, and 2 to represent the color red, white, and blue respectively.

```text
Input:  [2,0,2,1,1,0]
Output: [0,0,1,1,2,2]
```

## 推荐算法

**三路分区，原地把 0 放左边、2 放右边**

扫描位置之前依次是排好的 0 和 1，未检查区右边全是 2。遇到 0 时，要么它已在红区旁边，要么会换回一个已检查的 1，都可以继续前进。遇到 2 时，从右边换来的颜色未知，必须留在原处再看一次。

时间 O(n)，额外空间 O(1)。每轮未检查区都缩短一格。

## 伪代码

```text
红区末尾之后的位置 ← 0，扫描位置 ← 0，未检查区末尾 ← n − 1
当扫描位置还在未检查区内：
    若颜色为 0，与红区后的第一项交换，扩展红区，扫描位置前进
    若颜色为 1，扫描位置前进
    若颜色为 2，与未检查区末项交换，未检查区末尾左移
扫描结束，原数组已按红、白、蓝排列
```

## Solution

```java
class Solution {
    public void sortColors(int[] nums) {
        int red = 0, scan = 0, end = nums.length - 1;
        while (scan <= end) {
            if (nums[scan] == 0) {
                swap(nums, red, scan);
                red++;
                scan++;
            } else if (nums[scan] == 1) {
                scan++;
            } else {
                swap(nums, scan, end);
                end--;
            }
        }
    }

    private void swap(int[] a, int i, int j) {
        int x = a[i];
        a[i] = a[j];
        a[j] = x;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    public void sortColors(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        
        int index = 0;
        //Tao-Lu
        while(index <= right){
            if(nums[index] == 2){
                swap(nums, index, right--);
            } else if(nums[index] == 1) {
                index++;
            } else {
                swap(nums, index++, left++);
            }
        }
    }
    
    public void swap(int[] nums, int left, int right){
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
    }
}
/**
 * left 和 right 分别代表着左右两个栅栏   并不是传统意义上的 搜索指针   所以 while 循环里面  不需要 额外的 while 来搜索
 * 向左换 不需要 重新 比较 所以 index++, left++      left指针的左边要么是0 要么是1
 * 向右换 需要重新比较     所以 index不++， right--
 * #### One pass
- have two pointers, left/right
- start tracks red, end tracks blue. Swap red/blue to right position, and left++ or right--.
- leave white as is and it will be sorted automatically
- be very careful with index i: when swapping with index right, we do not know what is nums[right], so need to re-calculate index i .
- O(n)
- Note: this one pass solution does not work if there are more than 3 colors. Need to use the regular quick sorty.
 */
```
