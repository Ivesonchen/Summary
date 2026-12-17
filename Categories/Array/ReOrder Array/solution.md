# ReOrder Array

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an array of elements, reorder it as follow:

```text
{ N1, N2, N3, …, N2k } → { N1, Nk+1, N2, Nk+2, N3, Nk+3, … , Nk, N2k }

{ N1, N2, N3, …, N2k+1 } → { N1, Nk+1, N2, Nk+2, N3, Nk+3, … , Nk, N2k, N2k+1 }
```

Try to do it in place.

**Assumptions**

- The given array is not null

**Examples**

```text
{ 1, 2, 3, 4, 5, 6} → { 1, 4, 2, 5, 3, 6 }

{ 1, 2, 3, 4, 5, 6, 7, 8 } → { 1, 5, 2, 6, 3, 7, 4, 8 }

{ 1, 2, 3, 4, 5, 6, 7 } → { 1, 4, 2, 5, 3, 6, 7 }
```

## 推荐算法

**三次翻转换中间两段，递归交织两个等长部分**

把左右两半分别切成 A、B 和 C、D，其中 A 与 C 等长，B 与 D 等长。交换中间的 B、C 并保持各自内部顺序，得到 A、C、B、D。前后两段各自交织即可。原数组长度为奇数时，最后一项不参加。

时间 O(n log n)，原数组上完成翻转，递归栈占 O(log n) 空间。

## 伪代码

```text
取最大的偶数长度前缀，对它的两半执行交织，最后返回原数组
交织从起点开始、每半长为 h 的两段：
    若 h ≤ 1，已经交织好，直接返回
    令 t ← h 除以 2 向下取整
    左半切成 A、B，右半切成 C、D，A 和 C 各长 t
    分别翻转 B、C，再整体翻转这两段，得到 A、C、B、D
    递归交织前 2t 个元素
    递归交织后面 2(h − t) 个元素
```

## Solution

```java
class Solution {
    public int[] reorder(int[] array) {
        interleave(array, 0, array.length / 2);
        return array;
    }

    private void interleave(int[] a, int start, int half) {
        if (half <= 1) return;
        int t = half / 2;
        int middle = start + half;
        reverse(a, start + t, middle - 1);
        reverse(a, middle, middle + t - 1);
        reverse(a, start + t, middle + t - 1);
        interleave(a, start, t);
        interleave(a, start + 2 * t, half - t);
    }

    private void reverse(int[] a, int left, int right) {
        while (left < right) {
            int x = a[left];
            a[left++] = a[right];
            a[right--] = x;
        }
    }
}
```

## 原有笔记与解法

### 原始笔记

A B C | D E F G | 1 2 3 | 4 5 6 7

```text
    Chunk1  Chunk2    Chunk3  Chunk4

    A B C | 1 2 3 | D E F G | 4 5 6 7

    A B | 1 2 | C | 3 | D E | 4 5 | F G | 6 7

    A 1 B 2 C 3 D 4 E 5 F 6 G 7
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] reorder(int[] array) {
        // Write your solution here
        if (array.length % 2 == 1) {
            reorder(array, 0, array.length - 2);
        } else {
            reorder(array, 0, array.length - 1);
        }
        return array;
    }
   
    private void reorder(int[] array, int left, int right) {
        int length = right - left + 1;
        // Base case
        if(length <= 2){
            return;
        }
        int mid = left + length / 2;
        int lmid = left + length / 4;
        int rmid = left + length * 3 / 4;
        reverse(array, lmid, mid - 1);
        reverse(array, mid, rmid - 1);
        reverse(array, lmid, rmid - 1);  // 这三个 reverse 就是 实现了 block 平移交换

        reorder(array, left, left + 2 * (lmid - left) - 1);   // 还是一分为二
        reorder(array, left + 2 * (lmid - left), right);
    }

    private void reverse(int[] array, int start, int end) {
        while (start < end) {
            int temp = array[end];
            array[end] = array[start];
            array[start] = temp;
            start++;
            end--;
        }
    }
  }
```
