# Common Elements In Three Sorted Array

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Find all common elements in 3 sorted arrays.

**Assumptions**

- The 3 given sorted arrays are not null
- There could be duplicate elements in each of the arrays

**Examples**

```text
A = {1, 2, 2, 3}, B = {2, 2, 3, 5}, C = {2, 2, 4}, the common elements are [2, 2]
```

## 推荐算法

**三个指针同步前进，每次消耗当前最小值**

三项全相等才配成一组，记录一次并各走一步。否则至少有一项更大，且它后面的数不会变小，当前最小值在三个数组中已无法凑齐，可以同时推进所有指向最小值的指针。

时间 O(a + b + c)，其中 a、b、c 是三个数组的长度。额外空间 O(1)，另有 O(p) 空间存放 p 个公共元素。

## 伪代码

```text
三个指针都从各自数组开头出发，答案 ← 空列表
当三个数组都有剩余时：
    找到三个当前值中的最小值
    如果三者相等，向答案追加这个值一次
    每个当前值等于该最小值的指针都前进一步
只要有一个数组读完，就返回答案
```

## Solution

```java
import java.util.*;

class Solution {
    public List<Integer> common(int[] a, int[] b, int[] c) {
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length && k < c.length) {
            int min = Math.min(a[i], Math.min(b[j], c[k]));
            if (a[i] == b[j] && b[j] == c[k]) result.add(min);
            if (a[i] == min) i++;
            if (b[j] == min) j++;
            if (c[k] == min) k++;
        }
        return result;
    }
}
```

## 原有笔记与解法

### 原始笔记

stright forward

### 原始代码（仅供对照）

```java
public class Solution {
    public List<Integer> common(int[] a, int[] b, int[] c) {
      // Write your solution here
      int i =0, j = 0, k = 0;
      List<Integer> res = new ArrayList<>();
  
      while(i < a.length && j < b.length && k < c.length){
        if(a[i] == b[j] && b[j] == c[k]){
          res.add(a[i]);
          i++;
          j++;
          k++;
        } else if (a[i] < b[j]){
          i++;
        } else if (b[j] < c[k]){
          j++;
        } else {
          k++;
        }
      }
  
      return res;
    }
  }
```
