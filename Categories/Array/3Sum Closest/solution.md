# 3Sum Closest

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

Given an array S of n integers, find three integers in S such that the sum is closest to a given number, target. Return the difference  between the sum of the three integers and the given number. You may assume that each input would have exactly one solution.

**Example**

```text
  For example, given array S = {-1 2 1 -4}, and target = 1.
  The sum that is closest to the target is 2. (-1 + 2 + 1 = 2) and the difference is 1.
```

## 推荐算法

**固定一个数，夹逼另外两数并记录最小绝对差**

这里返回的是距离，不是最接近的和。固定首值后，若三数之和偏大，保持右端不动而增大左端只会更差，所以先更新距离，再减小右端。和偏小时反过来做，距离为零即可结束。

时间 O(n²)，额外空间 O(n) 用于排序副本。用 long 求差并在返回时检查 int 范围。

## 伪代码

```text
将副本升序排列，最佳距离 ← 正无穷
从前往后固定一个数，至少留下两个数：
    左、右指向剩余后缀的两端
    当左 < 右时：
        偏差 ← 三数之和 − 目标
        若偏差为 0，返回 0
        用偏差的绝对值更新最佳距离
        偏差为正时左移右端，否则右移左端
返回最佳距离
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int threeSumClosest(int[] num, int target) {
        int[] a = num.clone();
        Arrays.sort(a);
        long best = Long.MAX_VALUE;
        for (int i = 0; i < a.length - 2; i++) {
            int left = i + 1, right = a.length - 1;
            while (left < right) {
                long delta = (long) a[i] + a[left] + a[right] - target;
                if (delta == 0) return 0;
                best = Math.min(best, Math.abs(delta));
                if (delta > 0) right--;
                else left++;
            }
        }
        return Math.toIntExact(best);
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
先sort 然后 很简单的做一个 三指针的 遍历    然后mantain 一个 最小值value    O(n^2)
```

Tao-Lu

### 原始代码（仅供对照）

```java
public class Solution {
  public int threeSumClosest(int[] num, int target) {
    // Write your solution here

    int res = Integer.MAX_VALUE;
    Arrays.sort(num);

    for(int i= 0; i < num.length - 2; i++){
      int j = i + 1;
      int k = num.length - 1;

      while(j < k){
        int sum = num[i] + num[j] + num[k];
        if(sum > target){
          res = Math.min(res, Math.abs(target - sum));
          k--;
        } else {
          res = Math.min(res, Math.abs(target - sum));
          j++;
        }
      }
    }

    return res;
  }
}

/**
 *              [-1, 2, 1, -4]
 */

public int helper (int[] num, int target) {
  for(int i = 0; i < num.length - 2; i++) {
    for(int j = i + 1; j < num.length - 1; j++) {
      for(int k = j + 1; k < num.length; k++) {

      }
    }
  }
}
```
