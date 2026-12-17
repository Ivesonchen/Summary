# Minimum Three Array Distance

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

Given three sorted integer arrays, pick one element from each of them, what is the min value of |x - y| + |y - z| + |z - x|.

**Assumptions**

- The given three arrays are not null or empty.

**Examples**

```text
a = {1, 2, 3}

b = {4, 5}

c = {3, 4}
```

- The minimum value is |3 - 4| + |4 - 4| + |4 - 3| = 2

## 推荐算法

**把三段距离化成极差的两倍，推进最小值所在的数组**

把选出的三个值按大小记为小、中、大。小到中再到大的距离正好等于大减小，加上大到小便是两倍极差。若最小值不变，推进其他有序数组只会让最大值不变或增大，所以先推进最小值。

三数组总长为 N。时间 O(N)，额外空间 O(1)。用 long 计算距离，返回时检查 int 范围。

## 伪代码

```text
每个数组选首项，最佳距离 ← 正无穷
当三个数组都有候选项时：
    求当前三项的最小值和最大值
    用 2 × (最大值 − 最小值) 更新最佳距离
    如果距离已经为零，返回 0
    从取到最小值的数组中选一个，让它的指针前进
返回最佳距离
```

## Solution

```java
class Solution {
    public int minDistance(int[] a, int[] b, int[] c) {
        int i = 0, j = 0, k = 0;
        long best = Long.MAX_VALUE;
        while (i < a.length && j < b.length && k < c.length) {
            int min = Math.min(a[i], Math.min(b[j], c[k]));
            int max = Math.max(a[i], Math.max(b[j], c[k]));
            best = Math.min(best, 2L * ((long) max - min));
            if (best == 0) return 0;
            if (a[i] == min) i++;
            else if (b[j] == min) j++;
            else k++;
        }
        return Math.toIntExact(best);
    }
}
```

## 原有笔记与解法

### 原始笔记

吐了 这是eazy ？？

使用 Find the closest number using binary search

```text
然后进行“合理“的 循环     O(nlogn)
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int minDistance(int[] a, int[] b, int[] c) {
      // Write your solution here
      int min = Integer.MAX_VALUE;
  
      for(int i = 0; i < a.length; i++){
        int idxb = binarySearchGetMinIndex(b, a[i]);
        int idxc = binarySearchGetMinIndex(c, a[i]);
  
        min = Math.min(min, (Math.abs(a[i] - b[idxb]) + Math.abs(a[i] - c[idxc]) + Math.abs(b[idxb] - c[idxc])));
      }
  
      for(int j = 0; j < b.length; j++){
        int idxa = binarySearchGetMinIndex(a, b[j]);
        int idxc = binarySearchGetMinIndex(c, b[j]);
  
        min = Math.min(min, (Math.abs(b[j] - a[idxa]) + Math.abs(b[j] - c[idxc]) + Math.abs(a[idxa] - c[idxc])));
      }
  
      for(int k = 0; k < c.length; k++){
        int idxa = binarySearchGetMinIndex(a, c[k]);
        int idxb = binarySearchGetMinIndex(b, c[k]);
  
        min = Math.min(min, (Math.abs(c[k] - a[idxa]) + Math.abs(c[k] - b[idxb]) + Math.abs(a[idxa] - b[idxb])));
      }
  
      return min;
    }
  
    public int binarySearchGetMinIndex(int[] array, int target){
      int left = 0;
      int right = array.length - 1;
      while(left < right - 1){
        int mid = (left + right) / 2;
        if(array[mid] == target){
          return mid;
        } else if (array[mid] < target){
          left = mid;
        } else {
          right = mid;
        }
      }
      int leftAbs = Math.abs(array[left] - target);
      int rightAbs = Math.abs(array[right] - target);
  
      if(leftAbs <= rightAbs){
        return left;
      } else {
        return right;
      }
    }
  }
```
