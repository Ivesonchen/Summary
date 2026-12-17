# Trapping Rain Water

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given n non-negative integers representing an elevation map where the width of each bar is 1, compute how much water it is able to trap after raining.

For example,

```text
Given [0,1,0,2,1,0,1,3,2,1,2,1], return 6.
```

## 推荐算法

**记录两侧最高挡板，先结算挡板较低的一侧**

每一格的水深由两侧最高挡板中较低的那块决定。如果左侧最高挡板不高于右侧，就已经知道右侧能挡住这么高的水。此时左端柱子低于左挡板就补上高度差，高于它就更新挡板，不积水。

时间 O(n)，额外空间 O(1)。总水量用 long 累计，返回时检查 int 范围。

## 伪代码

```text
左、右围住整个数组，两侧已见最高值和水量都设为 0
当未处理区非空时：
    若左侧最高值不大于右侧最高值：
        用左端柱高更新左侧最高值
        水量增加 左侧最高值 − 左端柱高，左端前进
    否则：
        用右端柱高更新右侧最高值
        水量增加 右侧最高值 − 右端柱高，右端后退
返回总水量
```

## Solution

```java
class Solution {
    public int trapWater(int[] A) {
        int left = 0, right = A.length - 1;
        int leftMax = 0, rightMax = 0;
        long water = 0;
        while (left <= right) {
            if (leftMax <= rightMax) {
                leftMax = Math.max(leftMax, A[left]);
                water += leftMax - A[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, A[right]);
                water += rightMax - A[right];
                right--;
            }
        }
        return Math.toIntExact(water);
    }
}
```

## 原有笔记与解法

### 原始笔记

move lower wall, because lower wall is more likely to leak water.

### 原始代码（仅供对照）

```java
public class Solution {
    public int trapWater(int[] A) {
      // Write your solution here
      int left = 0;
      int right = A.length - 1;
      int leftMax = Integer.MIN_VALUE;
      int rightMax = Integer.MIN_VALUE;
      int res = 0;
  
      while(left < right){
        leftMax = Math.max(leftMax, A[left]);
        rightMax = Math.max(rightMax, A[right]);
        
        if(leftMax < rightMax){
          res += leftMax - A[left];
          left++;
        } else {
          res += rightMax - A[right];
          right--;
        }
      }
      return res;
    }
  }
```
