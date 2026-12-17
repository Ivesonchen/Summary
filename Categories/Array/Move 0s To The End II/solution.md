# Move 0s To The End II

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 3 - Hard |

## Problem

Given an array of integers, move all the 0s to the right end of the array.

The relative order of the elements in the original array need to be maintained.

**Assumptions**

- The given array is not null.

**Examples**

```text
{1} --> {1}
{1, 0, 3, 0, 1} --> {1, 3, 1, 0, 0}
```

## 推荐算法

**按出现顺序写回非零数，再把尾部补成零**

这里必须保持非零数的相对顺序。写指针指向下一个可用位置，只在遇到非零数时前进。扫描结束后，未写的格数恰好等于原数组中零的个数。

时间 O(n)，额外空间 O(1)，不分配新数组。

## 伪代码

```text
写指针 ← 0
从左向右扫描原数组：
    如果当前数非零：
        在写指针处写下当前数，再将写指针右移
把写指针及其右边的所有位置填成零
返回原数组
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int[] moveZero(int[] array) {
        int write = 0;
        for (int x : array) {
            if (x != 0) array[write++] = x;
        }
        Arrays.fill(array, write, array.length, 0);
        return array;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] moveZero(int[] array) {
      // Write your solution here
  
      int start = 0;
      for(int i = 0; i < array.length; i++){
        if(array[i] != 0) {
          int temp = array[i];
          array[i] = array[start];
          array[start++] = temp;
        }
      }
      return array;
    }
  }

 // 区别在于 要保持 顺序不变    所以不可以用 two pointer的方法
```
