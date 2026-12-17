# Number Of Pairs Diff To Target

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

Given an integer array, determine how many pairs of elements, the absolute value of the difference between the two elements is the given target value.

**Assumptions**

- There could be elements with duplicate value in the array, and each of the elements is considered different.
- The given array is not null and has length >= 2.

**Examples**

```text
array = {3, 1, 2, 1}, target = 2, there are 2 pairs { (3, 1), (3, 1) }
```

## 推荐算法

**用出现次数统计绝对差为目标的下标对**

对当前值 x，左边的 x − target 和 x + target 都能与它配对。按出现次数累加就能区分重复元素。目标为零时两种搭档相同，只查一次。先查再把 x 记入表中，每对只在右端出现时计数。

时间平均 O(n)，额外空间 O(n)。配对数用 long 累加，返回时检查 int 范围。

## 伪代码

```text
如果目标为负，返回 0
次数表 ← 空表，配对数 ← 0
从左向右读取每个 x：
    配对数增加表中 x − target 的次数，未出现算 0
    如果目标不为 0，再加上 x + target 的次数
    将表中 x 的次数加一
返回配对数
```

## Solution

```java
import java.util.*;

class Solution {
    public int pairs(int[] array, int target) {
        if (target < 0) return 0;
        Map<Long, Integer> freq = new HashMap<>();
        long count = 0;
        for (long x : array) {
            count += freq.getOrDefault(x - target, 0);
            if (target != 0) count += freq.getOrDefault(x + target, 0);
            freq.merge(x, 1, Integer::sum);
        }
        return Math.toIntExact(count);
    }
}
```

## 原有笔记与解法

### 原始笔记

Tao-Lu 双指针 实现排列组合  + 条件筛选

### 原始代码（仅供对照）

```java
public class Solution {
    public int pairs(int[] array, int target) {
      // Write your solution here
      Arrays.sort(array);
      int counter = 0;
  
      for(int i = 0; i < array.length - 1; i ++){
        int j = i + 1;
        while(j < array.length && array[j] - array[i] <= target){
          if(array[j] - array[i] == target){
            counter++;
          }
          j++;
        }
      }
      return counter;
    }
  }
```
