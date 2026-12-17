# Interleave Positive And Negative Elements

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 3 - Hard |

## Problem

Given an array with both positive and negative numbers in random order. Shuffle the array so that positive and negative numbers are put in position with even and odd indices, respectively.

If there are more positive/negative numbers, put them at the end of the array. The ordering of positive/negative numbers does not matter.

**Assumptions**

- The given array is not null.
- There is no 0 in the array.

**Examples**

```text
{1, 2, 3, 4, 5, -1, -1, -1} --> {1, -1, 2, -1, 3, -1, 4, 5}  (The ordering of positive/negative numbers do not matter)
```

## 推荐算法

**先按正负分区，再把负数依次换到奇数下标**

把所有正数放在前面，设正数个数为 p。每换好一对，已完成的前缀就多一个正数和一个负数，下一个负数仍在原负数区的下一格。只做正负两类都能提供的对数，多出来的同号元素留在末尾。

时间 O(n)，额外空间 O(1)。题目排除了零，也不要求同号元素保持原顺序。

## 伪代码

```text
正数个数 p ← 0
从头扫描数组：
    遇到正数就把它换到下标 p，再将 p 加一
配对数 ← p 和 n − p 的较小值
对从 0 开始的每一对 i：
    交换下标 2i + 1 与 p + i 的元素，让该对以负数结尾
返回原数组
```

## Solution

```java
class Solution {
    public int[] interleave(int[] array) {
        int positives = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > 0) {
                swap(array, positives, i);
                positives++;
            }
        }
        int pairs = Math.min(positives, array.length - positives);
        for (int i = 0; i < pairs; i++) {
            swap(array, 2 * i + 1, positives + i);
        }
        return array;
    }

    private void swap(int[] a, int i, int j) {
        int x = a[i];
        a[i] = a[j];
        a[j] = x;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public int[] interleave(int[] array) {
      // Write your solution here
  
      if(array.length <= 1) return array;
  
      // not in place sort   用 两个ArrayList 分别存 positive 和 negative number 然后 merge 到 res array里
  
      int len = array.length;
  
      int left = 0, right = len - 1;
  
      // sort function  左边是正数部分 右边是负数部分
      while(left <= right){
        if(array[left] < 0) {
          swap(array, left, right);
          right --;
        } else {
          left++;
        }
      }   //类似于 quicksort 的 partition， 用0作为pivot  左边都是正数 右边都是负数
  
      int i = 1;
      while(i < len && left < len){
        swap(array, i, left);
        left++;
        i += 2;
      }  
      // 然后 把右边的负数给插入到左边相应的位置
      return array;
    }
  
    public void swap(int[] array, int i, int j){
      int temp = array[i];
      array[i] = array[j];
      array[j] = temp;
    }
  }
```
