# Different Elements In Two Sorted Arrays

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

Given two sorted arrays a and b containing only integers, return two list of elements: the elements only in a but not in b, and the elements only in b but not in a.

Do it in one pass.

**Assumptions**

- The two given arrays are not null.

**Examples**

```text
a = {1, 2, 2, 3, 4, 5}

b = {2, 2, 2, 4, 4, 6}
```

- The returned two lists are:

```text
[

  [1, 3, 5],

  [2, 4, 6]  // there are two 2s in a, so there is one 2 in b not in a

]
```

## 推荐算法

**一次归并，抵消相同值，把多出的份数分开收集**

这里比较的是出现次数。比如 a 有两个 2，b 有三个 2，就要在第二行留下一个 2。相等时两边各消耗一份，不等时较小的值在对面不可能再出现，直接写入它所属的那一行。

时间 O(m + n)，两个缓冲区占 O(m + n) 空间，m、n 为数组长度。输出两行共 p 个数，另占 O(p) 空间。

## 伪代码

```text
准备两行缓冲区，两个读指针分别指向 a 和 b 的开头
当两边都还有元素时：
    若两值相等，两指针一起前进
    若 a 的值较小，写进第一行，只推进 a
    否则写进第二行，只推进 b
将 a 和 b 尚未读完的尾段分别追加到对应行
按实际写入长度截取两行，返回 [第一行, 第二行]
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int[][] diff(int[] a, int[] b) {
        int[] onlyA = new int[a.length], onlyB = new int[b.length];
        int i = 0, j = 0, sizeA = 0, sizeB = 0;
        while (i < a.length && j < b.length) {
            if (a[i] == b[j]) {
                i++;
                j++;
            } else if (a[i] < b[j]) {
                onlyA[sizeA++] = a[i++];
            } else {
                onlyB[sizeB++] = b[j++];
            }
        }
        while (i < a.length) onlyA[sizeA++] = a[i++];
        while (j < b.length) onlyB[sizeB++] = b[j++];
        return new int[][] {Arrays.copyOf(onlyA, sizeA), Arrays.copyOf(onlyB, sizeB)};
    }
}
```

## 原有笔记与解法

### 原始笔记

分析

### 原始代码（仅供对照）

```java
public class Solution {
    public int[][] diff(int[] a, int[] b) {
      // Write your solution here
      int[][] res = new int[2][];
      List<Integer> aList = new ArrayList<>();
      List<Integer> bList = new ArrayList<>();
  
      int i = 0, j = 0;
  
      while(i < a.length && j < b.length){
        if(a[i] < b[j]){
          aList.add(a[i]);
          i++;
        } else if (a[i] > b[j]){
          bList.add(b[j]);
          j++;
        } else {
          i++;
          j++;
        }
      }
  
      while(i < a.length){
        aList.add(a[i]);
        i++;
      }
  
      while(j < b.length){
        bList.add(b[j]);
        j++;
      }
  
      int[] aArray = new int[aList.size()];
      int[] bArray = new int[bList.size()];
      for(int m = 0; m < aList.size(); m++){
        aArray[m] = aList.get(m);
      }
      for(int m = 0; m < bList.size(); m++){
        bArray[m] = bList.get(m);
      }
      res[0] = aArray;
      res[1] = bArray;
  
      return res;
    }
  }
```
