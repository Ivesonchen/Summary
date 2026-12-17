# Array Deduplication III

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 3 - Hard |

## Problem

Given a sorted integer array, remove duplicate elements. For each group of elements with the same value do not keep any of them. Do this in-place, using the left side of the original array and and maintain the relative order of the elements of the array. Return the array after deduplication.

**Assumptions**

- The given array is not null

**Examples**

```text
{1, 2, 2, 3, 3, 3} → {1}
```

## 推荐算法

**先找出整段相同值，只写入长度为一的段**

有序数组中一个值只会出现在一个连续段里。看到段首时还不能决定要不要保留，必须先找到段尾。长度超过一的段连第一项也要删除。

时间 O(n)，原地扫描占 O(1) 额外空间，长度为 m 的返回数组另占 O(m)。

## 伪代码

```text
段首 ← 0，写入位置 ← 0
当段首未到数组末尾时：
    从段首向右找到第一个不同值的位置，找不到就取 n
    如果这一段只有一个数：
        把段首的值写到左侧空位，写入位置加一
    把段首移到下一段的开头
返回压缩后的有效前缀副本
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int[] dedup(int[] array) {
        int start = 0, write = 0;
        while (start < array.length) {
            int end = start + 1;
            while (end < array.length && array[end] == array[start]) end++;
            if (end == start + 1) array[write++] = array[start];
            start = end;
        }
        return Arrays.copyOf(array, write);
    }
}
```

## 原有笔记与解法

### 原始笔记

hashmap O(n) O(n)

三指针  相当于

slow 是基础指针

begin 和 fast 来测量重复数字的长度（有几个）

O(n) O(1)

Tao-Lu

### 原始代码（仅供对照）

```java
public class Solution {
  public int[] dedup(int[] array) {
    // Write your solution here

    int slow = 0;
    int fast = 0; 
    int begin = slow;

    while(fast < array.length){

      while(fast < array.length && array[begin] == array[fast]){
        fast++;
      }// 寻找 有重复的 有几个数值    begin 和 fast 之间找到的 是一个相同数字的 区间 【1， 1】， 2，2，

      if(fast - begin == 1){
        array[slow] = array[begin];   // 这个数字只出现一次
        slow ++;
        // begin ++
      }
      begin = fast;  // 不管是 找到区间 为 1 还是区间为多个(有重复的元素)  begin的那个指针都是要跟上 fast指针然后还是重新寻找的
    }

    int[] res = new int[slow];

    for(int i = 0; i < slow; i++){
      res[i] = array[i];
    }

    if(slow == 0){
      return new int[0];
    }
    return res;
  }
}
```
