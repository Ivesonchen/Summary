# Array Frequency Sort

| Field | Value |
| --- | --- |
| Company | Point72 |
| Difficulty | EASY |
| Topics | ARRAY, SORTING |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/point72/coding-questions/6a4fae8d665efda9311f5606/practice?questionId=6a4fae98665efda9311f5607 |

## Problem

*(This question is a variation of the LeetCode question [1636. Sort Array by Increasing Frequency](https://leetcode.com/problems/sort-array-by-increasing-frequency/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an array of integers `items`, sort the array so that values appearing **less frequently** come first. Among values with the **same frequency**, sort by value in **ascending** order.

**Constraints:**
- 1 ≤ `items.length` ≤ 2 × 10<sup>5</sup>
- 1 ≤ `items[i]` ≤ 10<sup>6</sup>

**Example 1:**
> **Input:** items = [8, 5, 5, 5, 5, 1, 1, 1, 4, 4]
> **Output:** [8, 4, 4, 1, 1, 1, 5, 5, 5, 5]
> **Explanation:** Sorting by frequency ascending then value ascending gives the following order:
> - 8 appears 1 time.
> - 4 appears 2 times.
> - 1 appears 3 times.
> - 5 appears 4 times.

**Example 2:**
> **Input:** items = [3, 1, 2, 2, 4]
> **Output:** [1, 3, 4, 2, 2]

**Example 3:**
> **Input:** items = [4, 5, 6, 5, 4, 3]
> **Output:** [3, 6, 4, 4, 5, 5]

## 推荐算法

**对不同数值按频次和数值排序，再按原次数展开**

相同数值的排序条件完全相同，最终必然相邻。先把所有副本合成一个带计数的条目，就只需比较不同的值。频次相同的两组也有明确顺序，数值小的在前。

设数组长度为 n、不同数值有 k 个。平均时间 O(n + k log k)，辅助空间 O(k)，另需 O(n) 的结果空间。

## 伪代码

```text
扫描数组，逐个累计每种数值的出现次数
从计数表取出所有不同数值，每种只取一次
按出现次数从少到多排列，次数相同时按数值从小到大排列
按排好的顺序逐个取值
    向结果数组连续写入该值，写入次数等于它的原始频次
返回填满的结果数组
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] itemsSort(int[] items) {
        Map<Integer, Integer> freq = new HashMap<>();

        for (int item : items) {
            freq.put(item, freq.getOrDefault(item, 0) + 1);
        }

        List<Integer> values = new ArrayList<>(freq.keySet());
        values.sort((a, b) -> {
            int freqCompare = Integer.compare(freq.get(a), freq.get(b));
            if (freqCompare != 0) {
                return freqCompare;
            }
            return Integer.compare(a, b);
        });

        int[] result = new int[items.length];
        int index = 0;
        for (int value : values) {
            int count = freq.get(value);
            for (int i = 0; i < count; i = i + 1) {
                result[index] = value;
                index = index + 1;
            }
        }

        return result;
    }
}
```

## Signature

```java
public int[] itemsSort(int[] items)
```

## Test cases

**Case 1**

```
Input:    items = [8, 5, 5, 5, 5, 1, 1, 1, 4, 4]
Expected: [8, 4, 4, 1, 1, 1, 5, 5, 5, 5]
```

**Case 2**

```
Input:    items = [3, 1, 2, 2, 4]
Expected: [1, 3, 4, 2, 2]
```

**Case 3**

```
Input:    items = [4, 5, 6, 5, 4, 3]
Expected: [3, 6, 4, 4, 5, 5]
```

**Case 4**

```
Input:    items = [3, 1, 2]
Expected: [1, 2, 3]
```

**Case 5**

```
Input:    items = [7, 7, 7, 2, 5]
Expected: [2, 5, 7, 7, 7]
```

**Case 6**

```
Input:    items = [42]
Expected: [42]
```

**Case 7**

```
Input:    items = [5, 5, 5]
Expected: [5, 5, 5]
```
