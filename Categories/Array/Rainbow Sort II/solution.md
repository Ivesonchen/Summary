# Rainbow Sort II

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 3 - Hard |

## Problem

Given an array of balls, where the color of the balls can only be Red, Green, Blue or Black, sort the balls such that all balls with same color are grouped together and from left to right the order is

```text
Red->Green->Blue->Black.
```

(Red is denoted by 0, Green is denoted by 1,  Blue is denoted by 2 and Black is denoted by 3).

**Examples**

```text
{0} is sorted to {0}
{1, 0} is sorted to {0, 1}
{1, 3, 1, 2, 0} is sorted to {0, 1, 1, 2, 3}
```

**Assumptions**

- The input array is not null.

## 推荐算法

**先把四种颜色分成两组，再分别原地分区**

以 2 为界，左边只能是红、绿，右边只能是蓝、黑。接着两组各做一次二分区就能排好 0、1、2、3。分区时记住第一个还没放入小颜色的位置，遇到小颜色就把它换到这里。

时间 O(n)，第一轮扫描全数组，第二轮扫描的两段总长也是 n。额外空间 O(1)。

## 伪代码

```text
分区操作接收一段数组和分界值：
    写入位置 ← 该段开头
    依次检查这一段的每个位置：
        若颜色小于分界值，与写入位置交换，再将写入位置右移
    返回写入位置，作为两组的分界
以 2 对整个数组分区，记下分界位置
对分界左侧以 1 分区，从分界开始的右侧以 3 分区
返回原数组
```

## Solution

```java
class Solution {
    public int[] rainbowSortII(int[] array) {
        int split = partition(array, 0, array.length, 2);
        partition(array, 0, split, 1);
        partition(array, split, array.length, 3);
        return array;
    }

    private int partition(int[] a, int from, int to, int boundary) {
        int write = from;
        for (int i = from; i < to; i++) {
            if (a[i] < boundary) {
                int x = a[i];
                a[i] = a[write];
                a[write++] = x;
            }
        }
        return write;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] rainbowSortII(int[] array) {
      // Write your solution here
  
      // 一遍 for 循环   把 red 0 的数给换到最左边    然后就转化成了 rainbow sort 1
      int start = 0;
      for(int i = 0; i < array.length; i++){
        if(array[i] == 0){
          //swap(i, start)
          swap(array, i, start);

          start ++;
        }
      }// red 0 给换到了最左边
  
      // if(start >= array.length) break;
      int right = array.length - 1;
      int left = start;
      while(start <= right){
        if(array[start] == 3){
          swap(array, start, right--);
        } else if (array[start] == 2){
          start++;
        } else {
          swap(array, start++, left++);
        }
      }
      return array;
    }
  
    public void swap(int[] array, int left, int right){
      int temp = array[left];
      array[left] = array[right];
      array[right] = temp;
    }
  }
```
