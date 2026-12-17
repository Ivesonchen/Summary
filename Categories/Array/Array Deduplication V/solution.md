# Array Deduplication V

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 3 - Hard |

## Problem

Given an integer array(not guaranteed to be sorted), remove adjacent repeated elements. For each group of elements with the same value keep at most two of them. Do this in-place, using the left side of the original array and maintain the relative order of the elements of the array. Return the final array.

**Assumptions**

- The given array is not null

**Examples**

```text
{1, 2, 2, 3, 3, 3} --> {1, 2, 2, 3, 3}

{2, 1, 2, 2, 2, 3} --> {2, 1, 2, 2, 3}
```

## 推荐算法

**不排序，同时检查已写前缀末尾的两个值**

限制针对连续段。比如 [2, 1, 2] 中最后一个 2 与倒数第二个已写值相同，但被 1 隔开，不能丢。只有已写的最后两项都等于当前值时，当前值才是本段多余的一份。

时间 O(n)，额外工作空间 O(1)，返回前缀的 m 个数占 O(m) 空间。

## 伪代码

```text
保留长度 ← 0
按原顺序逐个取值 x：
    若已保留至少两项，且末尾两项都等于 x：
        跳过本次出现
    否则在保留区末尾追加 x，保留长度加一
复制保留区并返回
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int[] dedup(int[] array) {
        int size = 0;
        for (int x : array) {
            if (size >= 2 && array[size - 1] == x && array[size - 2] == x) {
                continue;
            }
            array[size++] = x;
        }
        return Arrays.copyOf(array, size);
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
还是三指针的做法     注意最外层的while循环条件 永远是以 最 fast的那个指针 为条件
```

Tao-Lu

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] dedup(int[] array) {
      // Write your solution here
      int start = 0, slow = 0, fast = 0;
      while(fast < array.length){
        while(fast < array.length && array[slow] == array[fast]){
          fast++;
        }
        
        if(fast - slow <= 2){
          for(int i = slow; i < fast; i++){
            array[start] = array[i];
            start++; 
          }
        } else {
          for(int i = slow; i < slow + 2; i++){
            array[start] = array[i];
            start++; 
          }
        }
        slow = fast;
      }
  
      return Arrays.copyOfRange(array, 0, start);
    }
}
```
