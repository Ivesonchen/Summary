# 2 Sum Closest

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

Find the pair of elements in a given array that sum to a value that is closest to the given target number. Return the values of the two numbers.

**Assumptions**

- The given array is not null and has length of at least 2

**Examples**

```text
A = {1, 4, 7, 13}, target = 7, closest pair is 1 + 7 = 8, return [1, 7].
```

## 推荐算法

**排序后用双指针保留误差最小的数对**

题目要两个值，不用追踪原下标。若当前和偏小，让左端与更小的右端配对只会离目标更远，所以先记录当前误差，再移走左端。和偏大时同理移走右端。误差相同时保留先遇到的一对。

时间 O(n log n)，额外空间 O(n)，包括排序用的数组副本。

## 伪代码

```text
复制数组并升序排序，左、右指向副本的两端
最小误差 ← 正无穷，最佳数对 ← 空
当左 < 右时：
    和 ← 两端之和，误差 ← 和与目标的绝对差
    如果误差更小，更新最小误差并保存两端的值
    如果和等于目标，结束搜索
    如果和偏小，右移左端；否则左移右端
返回最佳数对
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> closest(int[] array, int target) {
        int[] a = array.clone();
        Arrays.sort(a);
        int left = 0, right = a.length - 1;
        long best = Long.MAX_VALUE;
        List<Integer> pair = List.of();
        while (left < right) {
            long sum = (long) a[left] + a[right];
            long error = Math.abs(sum - target);
            if (error < best) {
                best = error;
                pair = List.of(a[left], a[right]);
            }
            if (sum == target) break;
            if (sum < target) left++;
            else right--;
        }
        return pair;
    }
}
```

## 原有笔记与解法

### 原始笔记

option 1: brute force 的话 n ^ 2

option 2: ez O(nlogn)

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> closest(int[] array, int target) {
      // Write your solution here
        if(array==null || array.length<2) {
          return null;
        }
      List<Integer> res = new ArrayList<>();
      Arrays.sort(array);
      // res =  Arrays.asList(array[0], array[1]);
      // if(array.length == 2) return res;
  
      int dis = Integer.MAX_VALUE;
      int left = 0, right = array.length - 1;
      while(left < right){
        int sum = array[left] + array[right];
        int tempDis = Math.abs(target - sum);             
        if(tempDis < dis){
          res = Arrays.asList(array[left], array[right]);
          dis = tempDis;
        }
  
        if(sum > target){
          right--;
        } else if (sum < target){
          left++;
        } else {
          return res;
        }
      }
      return res;
    }
}
```
