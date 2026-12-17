# 2 Difference In Sorted Array

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

```text
Given a sorted array A, find a pair (i, j) such that A[j] - A[i] is identical to a target number(i != j).
```

If there does not exist such pair, return a zero length array.

**Assumptions**

- The given array is not null and has length of at least 2.
- If more than one pair of index exits, return the one with ascending order.

**Examples**

```text
A = {1, 2, 3, 6, 9}, target = 2, return {0, 2} since A[2] - A[0] == 2.
A = {1, 2, 3, 6, 9}, target = -2, return {2, 0} since A[0] - A[2] == 2.
```

## 推荐算法

**用同向双指针寻找指定间距，再按目标符号返回下标**

升序数组中，右端值减左端值非负。差偏小就右移右端，差偏大就右移左端。两个指针都从小下标开始，首次命中就是最靠前的解。目标为负时要交换返回顺序，才能满足 A[j] − A[i] = target。

时间 O(n)，额外空间 O(1)。先把目标转成 long 再取绝对值，能处理最小的 int。

## 伪代码

```text
间距 ← 目标的绝对值，左 ← 0，右 ← 1
当右还在数组内时：
    差 ← 数组[右] − 数组[左]
    如果差等于间距：
        目标为负时返回 [右, 左]，否则返回 [左, 右]
    如果差偏小，右端前进一步；否则左端前进一步
    如果左右重合，让右端再前进一步
未找到不同位置组成的解，返回空数组
```

## Solution

```java
class Solution {
    public int[] twoDiff(int[] array, int target) {
        long gap = Math.abs((long) target);
        int left = 0, right = 1;
        while (right < array.length) {
            long diff = (long) array[right] - array[left];
            if (diff == gap) {
                return target < 0 ? new int[] {right, left} : new int[] {left, right};
            }
            if (diff < gap) right++;
            else left++;
            if (left == right) right++;
        }
        return new int[0];
    }
}
```

## 原有笔记与解法

### 原始笔记

题目上说了是 sorted array 要使用有序这个性质  worst case O(n^2) 然后使用双指针i j 不停地 找遍所有组合

```text
使用 取绝对值  然后 拉大i 和 j 之间的距离    由于这个数组是个 sorted  那么实际上就是逐渐使 差值 增加到 target  结束与差值大于target
```

Tao-Lu 双指针 实现排列组合  + 条件筛选

### 原始代码（仅供对照）

```java
public class Solution {
  public int[] twoDiff(int[] array, int target) {
    // Write your solution here
    for(int i = 0; i < array.length - 1; i++){
      int j = i;
      while(Math.abs(array[j] - array[i]) <= Math.abs(target)){
        j++;
        if(array[j] - array[i] == target){
          return new int[]{i, j};
        }
        if(array[i] - array[j] == target){
          return new int[]{j, i};
        }
      }
    }
    return new int[0];
  }
}

// 双指针 按道理移动
public int[] twoDiff(int[] array, int target){
    
  int i = 0;
  int j = i + 1;

  while(j < array.length && i < array.length){
    if(i != j && Math.abs(array[j] - array[i]) == Math.abs(target)){
      if(array[j] - array[i] == target){
        return new int[]{i, j};
      }
      if(array[i] - array[j] == target){
        return new int[]{j, i};
      }
    } else if (Math.abs(array[j] - array[i]) > Math.abs(target)){
      i++;
    } else {
      j++;
    }
  }

  return new int[0];
}
```
