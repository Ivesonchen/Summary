# InsertionSort

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 1 - Basic |

## Problem

Given an array of integers, sort the elements in the array in ascending order. The insertion sort algorithm should be used to solve this problem.

**Examples**

```text
{1, 2, 3} is sorted to {1, 2, 3}
{4, 2, -3, 6, 1} is sorted to {-3, 1, 2, 4, 6}
```

**Corner Cases**

- What if the given array is null? In this case, we do not need to do anything.
- What if the given array is of length zero? In this case, we do not need to do anything.

## 推荐算法

**插入排序，把当前数放入左边已排好的前缀**

前缀有序，所以只需从末端向左寻找插入位置。先保存当前数，再把比它大的数逐个右移，空出来的位置就是它该去的地方。不移动相等的数，能保持它们原来的先后顺序。

已升序时只比较相邻项，时间 O(n)。平均和最坏时间 O(n²)，额外空间 O(1)。

## 伪代码

```text
数组为 null 或长度小于 2 时原样返回
从第二项开始依次扩展有序前缀：
    暂存当前数，把当前位置视为空位
    当空位左边有数且它大于暂存值时：
        将左边的数右移一格，空位左移
    把暂存值填入最终的空位
返回排好的原数组
```

## Solution

```java
class Solution {
    public int[] sort(int[] array) {
        if (array == null || array.length < 2) return array;
        for (int i = 1; i < array.length; i++) {
            int value = array[i];
            int hole = i;
            while (hole > 0 && array[hole - 1] > value) {
                array[hole] = array[hole - 1];
                hole--;
            }
            array[hole] = value;
        }
        return array;
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
{4, 2, -1, 0}
```

```text
  从 第二位置的 数开始    取出此位置上的数 存为 key，
  然后 向前比较 条件为 index >= 0 && key还比 pre位置的 值 小
  循环中 把 pre位置的值 顺便的 往后 复制移动 pre--
  蹦出循环的时候 把key放到该放的位置上 (注意 该放的位置是 pre + 1)
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] sort(int[] array) {
      // Write your solution here
  
      for(int i = 1; i < array.length; i++){
        int key = array[i];
        int pre = i - 1;
  
        while(pre >= 0 && key < array[pre]){
          array[pre+1] = array[pre];
          pre--;
        }
        array[pre+1] = key;
      }
  
      return array;
    }
}
  
/**
 * Worst complexity: n^2
   Average complexity: n^2
   Best complexity: n
   Space complexity: 1
 */
```
