# 2 Sum Smaller

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 4 - Advanced |

## Problem

Determine the number of pairs of elements in a given array that sum to a value smaller than the given target number.

**Assumptions**

- The given array is not null and has length of at least 2

**Examples**

```text
A = {1, 2, 2, 4, 7}, target = 7, number of pairs is 6({1,2}, {1, 2}, {1, 4}, {2, 2}, {2, 4}, {2, 4})
```

## 推荐算法

**排序后一次数出一整段合法搭档**

若最左值加最右值严格小于目标，左端与中间的任一位置也能成对，共有 右 − 左 对。否则，右端连最小的搭档都不能选。这里按位置计数，两个相同的值仍是两个选择。

时间 O(n log n)，额外空间 O(n) 用于副本。用 long 累计，返回时检查计数能否用 int 表示。

## 伪代码

```text
把数组副本按升序排好，左、右从两端出发，计数 ← 0
当左 < 右时：
    如果两端之和严格小于目标：
        计数增加 右 − 左
        右移左端，换下一个较小的数
    否则左移右端，排除这个较大的数
返回计数
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int smallerPairs(int[] array, int target) {
        int[] a = array.clone();
        Arrays.sort(a);
        int left = 0, right = a.length - 1;
        long count = 0;
        while (left < right) {
            if ((long) a[left] + a[right] < target) {
                count += right - left;
                left++;
            } else {
                right--;
            }
        }
        return Math.toIntExact(count);
    }
}
```

## 原有笔记与解法

### 原始笔记

```text
option 1 : brute force   O(n) ？?  O(n ^ 2)
```

```text
option 2: sort + 双指针    O(nLogn);
```

### 原始代码（仅供对照）

```java
public class Solution {
    public int smallerPairs(int[] array, int target) {
      // Write your solution here
      int counter = 0;
  
      for(int i = 0; i < array.length; i ++) {
        for(int j = i + 1; j < array.length; j++){
          int sum = array[i] + array[j];
          if(sum < target){
            counter++;
          }
        }
      }
  
      return counter;
    }

    public int smallerPairs(int[] array, int target) {
        // Write your solution here
        Arrays.sort(array);
        int counter = 0;
        int i = 0, j = array.length - 1;
    
        while(i < j){
          int sum = array[i] + array[j];
    
          if(sum < target){
            counter += j - i; // 当遇到合适的区间的时候 直接计算 个数     1  2  3  4  5            target = 6
            i++;              //                                    i        j               此时i到j 有三个组合
          } else {
            j--;
          }
        }
    
        return counter;
      }
}
```
