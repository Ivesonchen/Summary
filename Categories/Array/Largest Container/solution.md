# Largest Container

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given n non-negative integers a1, a2, ..., an , where each represents a point at coordinate (i, ai). n vertical lines are drawn such that the two endpoints of line i is at (i, ai) and (i, 0). Find two lines, which together with x-axis forms a container, such that the container contains the most water.

Note: You may not slant the container and n is at least 2.

## 推荐算法

**从最宽的容器开始，每次移走较短的边**

容量等于两条线之间的距离乘较短线的高度。保留短边而内移另一边，宽度变小，水位又不可能高过短边，所以不可能得到更大的容量。等高时可以任选一边移走。

时间 O(n)，额外空间 O(1)。用 long 计算面积，返回时检查 int 范围。

## 伪代码

```text
左、右指向最外面的两条线，最大容量 ← 0
当左 < 右时：
    水位 ← 左右高度的较小值
    用 水位 × (右 − 左) 更新最大容量
    如果左边不比右边高，右移左指针
    否则左移右指针
返回最大容量
```

## Solution

```java
class Solution {
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        long best = 0;
        while (left < right) {
            int level = Math.min(height[left], height[right]);
            best = Math.max(best, (long) level * (right - left));
            if (height[left] <= height[right]) left++;
            else right--;
        }
        return Math.toIntExact(best);
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        
        int res = Integer.MIN_VALUE;
        
        while(left < right){
            res = Math.max(res, (Math.min(height[left], height[right]) * (right - left)));
            if(height[left] < height[right]){  // 注意两个指针的移动条件  总是移动那个小的指针 这样才有可能遇到更大的面积
                left ++;
            } else {
                right --;
            }
        }
        return res;
    }
}
```
