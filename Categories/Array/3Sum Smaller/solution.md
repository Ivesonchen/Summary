# 3Sum Smaller

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

```text
Given an array of n integers nums and a target, find the number of index triplets i, j, k with 0 <= i < j < k < n that satisfy the condition nums[i] + nums[j] + nums[k] < target.

For example, given nums = [-2, 0, 1, 3], and target = 2.
```

Return 2. Because there are two triplets which sums are less than 2:

```text
[-2, 0, 1]
[-2, 0, 3]
```

## 推荐算法

**固定第一项，批量统计严格小于目标的三元组**

排序改变位置的先后，却不会改变能选出的三元素组合数。若固定项加上左右两端仍小于目标，第三项就能选左端之后直到右端的任一位置。相同数值来自不同位置，要分别计数。

时间 O(n²)，额外空间 O(n) 用于副本。用 long 累加，转回 int 时检查范围。

## 伪代码

```text
将数组副本从小到大排列，计数 ← 0
依次固定下标 i，直到剩余元素不足两个：
    左 ← i + 1，右 ← 末尾下标
    当左 < 右时：
        如果三个位置的和小于目标：
            计数增加 右 − 左
            将左端向右移一位
        否则将右端向左移一位
返回计数
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int threeSumSmaller(int[] num, int target) {
        int[] a = num.clone();
        Arrays.sort(a);
        long count = 0;
        for (int i = 0; i < a.length - 2; i++) {
            int left = i + 1, right = a.length - 1;
            while (left < right) {
                long sum = (long) a[i] + a[left] + a[right];
                if (sum < target) {
                    count += right - left;
                    left++;
                } else {
                    right--;
                }
            }
        }
        return Math.toIntExact(count);
    }
}
```

## 原有笔记与解法

### 原始笔记

注意这里给的数组 是 无顺序的
1. 暴力解的话 就变成 n^3 复杂度

2. 先排序 nLogn
   然后使用三个指针 比较

### 原始代码（仅供对照）

```java
public class Solution {
    public int threeSumSmaller(int[] num, int target) {
      // Write your solution here
      int res = 0;
      Arrays.sort(num);
  
      for(int i = 0; i < num.length - 2; i++){
        int j = i + 1;
        int k = num.length - 1;
  
        while(j < k){
          if(num[i] + num[j] + num[k] >= target){
            k--;
          } else {
            res += k - j;
            j++;
          }
        }
      }
      return res;
    }
}
```
