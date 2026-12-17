# Rainbow Sort III

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 3 - Hard |

## Problem

Given an array of balls with k different colors denoted by numbers 1- k, sort the balls.

**Examples**

```text
  k=1, {1} is sorted to {1}
  k=3, {1, 3, 2, 1, 2} is sorted to {1, 1, 2, 2, 3}
  k=5, {3, 1, 5, 5, 1, 4, 2} is sorted to {1, 1, 2, 3, 4, 5, 5}
```

**Assumptions**

```text
  The input array is not null.
  k is guaranteed to be >= 1.
  k << logn.
```

## 推荐算法

**用 k 个计数器记录颜色，再按编号写回**

颜色编号从 1 到 k，而且 k 很小。每种颜色只需记录出现了几次，无须比较两个球。让编号 c 对应下标 c − 1，按编号依次写回相应数量，没出现的颜色自然跳过。

时间 O(n + k)，计数数组占 O(k) 额外空间，结果写回原数组。

## 伪代码

```text
为颜色 1 到 k 各准备一个初值为 0 的计数器
遍历所有球，把对应颜色的计数加一
写入位置 ← 0
按从小到大的顺序枚举颜色 c：
    重复该颜色的出现次数：
        在写入位置放入 c，写入位置加一
返回原数组
```

## Solution

```java
class Solution {
    public int[] rainbowSortIII(int[] array, int k) {
        int[] count = new int[k];
        for (int color : array) count[color - 1]++;
        int write = 0;
        for (int i = 0; i < k; i++) {
            for (int copies = count[i]; copies > 0; copies--) {
                array[write++] = i + 1;
            }
        }
        return array;
    }
}
```

## 原有笔记与解法

### 原始笔记

Two pass,  count sort. 用一个数组来计算 array 中出现的所有次数 然后利用这些计数 重新生成一个 所要求的的 array O(n) O(k)

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] rainbowSortIII(int[] array, int k) {
      // Write your solution here
      int[] count = new int[k];
  
      for(int i = 0; i < array.length; i++){
        count[array[i]-1] ++;
      }
  
      int start = 0;
      for(int i = 0; i < k; i++){
        for(int j = 0; j < count[i]; j++){
          array[start++] = i + 1;
        }
      }
  
      return array;
    }
}

// Interesting
/** 
 * O(nLok) O(1)
 * 有点利用 quicksort中的 partition 的 思想
 * 使用 规定的 k 带来确定的每次 partition 中的 piviot 的值
 * 然后这个递归结束条件中还要加上color 最终指向一个color
 */
public int[] rainbowSortIII(int[] array, int k) {

  if(array.length <= 1) return array;

  doRainBowSort(array, 0, array.length - 1, 1, k);

  return array;
}

public void doRainBowSort(int[] array, int left, int right, int colorFrom, int colorTo){
  if(left >= right) return;
  if(colorFrom >= colorTo) return;

  int i = left, j = right;
  int color = (colorFrom + colorTo) / 2;

  while(i <= j){

    while(i <= right && array[i] <= color){
      i ++;
    }

    while(left <= j && array[j] > color){
      j --;
    }

    if(i <= j){
      int temp = array[i];
      array[i] = array[j];
      array[j] = temp;
      i++;
      j--;
    }
  }

  doRainBowSort(array, left, j, colorFrom, color);
  doRainBowSort(array, i, right, color + 1, colorTo);
}
```
