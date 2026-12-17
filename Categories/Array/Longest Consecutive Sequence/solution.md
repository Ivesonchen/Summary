# Longest Consecutive Sequence

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence. You must write an algorithm that runs in O(n).

```text
Example: nums = [100,4,200,1,3,2] -> 4  (the sequence 1,2,3,4)
```

## 推荐算法

**用集合去重，只从没有前驱的数开始计长**

连续指值相差一，不要求原下标相邻。若 x − 1 存在，从 x 开始数就会重复扫描同一段。只从每段的最小值出发，每个不同的数在向右扩展时只会被计入一次。

时间平均 O(n)，集合占 O(n) 空间。用 long 查前驱和后继，避免把 int 的最大值与最小值误接成一段。

## 伪代码

```text
把所有数放入集合，最长长度 ← 0
枚举集合里的每个不同值 x：
    若集合有 x − 1，跳过 x
    从 x 开始，逐个查找连续的后继值，直到第一个缺失的值
    用 缺失值 − x 更新最长长度
返回最长长度
```

## Solution

```java
import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Long> values = new HashSet<>();
        for (int x : nums) values.add((long) x);
        int best = 0;
        for (long start : values) {
            if (values.contains(start - 1)) continue;
            long end = start + 1;
            while (values.contains(end)) end++;
            best = Math.max(best, (int) (end - start));
        }
        return best;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：把所有数丢进 HashSet。只从"序列起点"开始向上数： 若 num - 1 不在集合中，num 才是某段连续序列的起点，从它开始一直找 num+1、num+2... 这个判断保证每段序列只被完整遍历一次，所以总体仍是 O(n) 而不是 O(n^2)。

Time  O(n) - each number is visited at most twice (once as a candidate start,

```text
             once while walking up its own sequence).
```

Space O(n) - the hash set.

### 原始代码（仅供对照）

```java
public class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numberSet = new HashSet<>();
        for (int num : nums) {
            numberSet.add(num);
        }

        int longestLength = 0;
        for (int num : numberSet) {
            // Only start counting from the beginning of a run.
            if (numberSet.contains(num - 1)) {
                continue;
            }

            int currentNumber = num;
            int currentLength = 1;
            while (numberSet.contains(currentNumber + 1)) {
                currentNumber++;
                currentLength++;
            }
            longestLength = Math.max(longestLength, currentLength);
        }

        return longestLength;
    }
}
```
