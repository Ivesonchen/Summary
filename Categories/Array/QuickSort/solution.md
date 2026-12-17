# QuickSort

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 1 - Basic |

## Problem

Given an array of integers, sort the elements in the array in ascending order. The quick sort algorithm should be used to solve this problem.

**Examples**

```text
{1} is sorted to {1}
{1, 2, 3} is sorted to {1, 2, 3}
{3, 2, 1} is sorted to {1, 2, 3}
{4, 2, -3, 6, 1} is sorted to {-3, 1, 2, 4, 6}
```

**Corner Cases**

- What if the given array is null? In this case, we do not need to do anything.
- What if the given array is of length zero? In this case, we do not need to do anything.

## 推荐算法

**随机选基准做三路快速排序，只递归较短的一侧**

把小于、等于、大于基准的数分成三段，所有等值元素一次就能归位。随机选基准能降低持续分区失衡的概率。先递归较短段，较长段留在本层循环里处理，每次加深调用栈时问题规模至少减半。

期望时间 O(n log n)，最坏时间 O(n²)。分区直接交换原数组元素，递归栈最多占 O(log n) 空间。

## 伪代码

```text
若数组为 null 或不足两项，原样返回
快速排序整个数组后返回它
快速排序一段时，只要长度大于 1 就重复：
    在本段中随机选一个值作为基准，开始时整段都未检查
    当未检查区非空时，查看它的首项：
        小于基准就换到小值区末尾，推进扫描位置
        大于基准就换到未检查区末尾，缩短右边界，重新检查换来的值
        等于基准只需推进扫描位置
    跳过中间的等值段，递归排序左右两段中较短的那段
    将较长段作为下一轮处理的区间
```

## Solution

```java
import java.util.concurrent.ThreadLocalRandom;

class Solution {
    public int[] quickSort(int[] array) {
        if (array == null || array.length < 2) return array;
        sort(array, 0, array.length - 1);
        return array;
    }

    private void sort(int[] a, int left, int right) {
        while (left < right) {
            int pivot = a[ThreadLocalRandom.current().nextInt(left, right + 1)];
            int low = left, scan = left, high = right;
            while (scan <= high) {
                if (a[scan] < pivot) {
                    swap(a, low++, scan++);
                } else if (a[scan] > pivot) {
                    swap(a, scan, high--);
                } else {
                    scan++;
                }
            }
            if (low - left < right - high) {
                sort(a, left, low - 1);
                left = high + 1;
            } else {
                sort(a, high + 1, right);
                right = low - 1;
            }
        }
    }

    private void swap(int[] a, int i, int j) {
        int x = a[i];
        a[i] = a[j];
        a[j] = x;
    }
}
```

## 原有笔记与解法

### 原始笔记

The key process in quickSort is partition().

```text
  Target of partitions is, given an array and an element x of array as pivot,
  put x at its correct position in sorted array and put all smaller elements (smaller than x) before x,
  and put all greater elements (greater than x) after x. All this should be done in linear time.
  注意 i 的变化
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] quickSort(int[] array) {
      // Write your solution here
      doQuickSort(array, 0, array.length-1);
      return array;
    }
  
    public void doQuickSort(int[] array, int l, int r){
      if(l < r){
        int pivodIndex = partition(array, l, r);
  
        doQuickSort(array, l, pivodIndex - 1);
        doQuickSort(array, pivodIndex + 1, r);
      }
    }
  
    public int partition(int[] array, int l, int r){
  
      int pivod = array[r];
      int i = l - 1;
  
      for(int j = l; j <= r; j ++){
        if(array[j] < pivod){
          i ++;
          int temp = array[i];
          array[i] = array[j];
          array[j] = temp;
        }
      }
  
      // 将pivod 转移到i + 1的位置
      // int temp = array[r];
      array[r] = array[i + 1];
      array[i + 1] = pivod;
  
      return i + 1;
    }
  }
  
/**
 * Worst complexity: n^2
   Average complexity: n*log(n)
   Best complexity: n*log(n)
 */
```
