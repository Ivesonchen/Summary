# Array Deduplication I

| Field | Value |
| --- | --- |
| Category | Array |
| Group | 3 - Hard |

## Problem

Given a sorted integer array, remove duplicate elements. For each group of elements with the same value keep only one of them. Do this in-place, using the left side of the original array and maintain the relative order of the elements of the array. Return the array after deduplication.

## 推荐算法

**在有序数组左侧原地保留每个值的第一份**

相同值在有序数组中连成一段，只要比较当前值和最后写下的值就知道是否进入了新段。写入位置从不超过读取位置，所以压缩前缀不会覆盖还没读的数。

时间 O(n)，原地压缩的额外空间 O(1)。Java 数组长度固定，返回长度为 m 的前缀副本另占 O(m) 空间。

## 伪代码

```text
已写长度 ← 0
顺序读取原数组中的每个值：
    如果还没有写过，或当前值与已写末项不同：
        把当前值写到下标为已写长度的位置
        已写长度加一
复制并返回已写前缀
```

## Solution

```java
import java.util.Arrays;

class Solution {
    public int[] dedup(int[] array) {
        int size = 0;
        for (int x : array) {
            if (size == 0 || array[size - 1] != x) {
                array[size++] = x;
            }
        }
        return Arrays.copyOf(array, size);
    }
}
```

## 原有笔记与解法

### 原始笔记

deduplication  想到 set的 特性  不太用想到 双指针的 奇淫技巧

### 原始代码（仅供对照）

```java
public class Solution {
  public int[] dedup(int[] array) {
    // Write your solution here
    int i = 0;
    int j = 0;

    Set<Integer> set = new HashSet<>();

    while(j < array.length) {
      if(!set.contains(array[j])){
        array[i] = array[j];
        set.add(array[j]);
        i++;
      }
      j++;
    }

    int[] res = new int[i];

    for(int m = 0; m < i; m++){
      res[m] = array[m];
    }

    return res;
    //    return Arrays.copyOfRange(array, 0, start);
  }
}

// 比较 i 和 start - 1 的值   如果不等  说明此位置的值是可以的   count 是可以进入下一个位置的
// start 就是下一个不同的数应该放的位置
public static int removeDuplicates(int[] nums) {
  if (nums == null || nums.length == 0) return 0;
  int start = 1;
  for (int i = 1; i < nums.length; i++) {
      if (nums[start - 1] != nums[i]) {
          nums[start++] = nums[i];
      }
  }
  return start;
}
```
