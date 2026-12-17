# Build the Longest Spike

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | SORTING, GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67d83d0b1989183df53824ec/practice?questionId=67d842e41989183df53824ed |

## Problem

A **spike** is defined as a sequence of integers that first strictly increases and then strictly decreases. The peak element belongs to both the increasing and the decreasing parts. For example, [4, 5, 7, 6, 3, 2] is a valid spike, but [1, 1, 5, 4, 3] is not because the first part is not strictly increasing.

You are given an array `arr` with *N*  integers. Your goal is to build the longest possible spike by choosing and reordering some (or all) numbers from the array. Determine the **maximum** length of the spike that the array can build.

**Constraints:**
- 1 ≤ *N* ≤ 100,000
- 1 ≤ `arr[i]` ≤ 1,000,000

**Example 1:**
> **Input:** arr = [2, 5, 3, 2, 4, 1]
> **Output:** 6
> **Explanation:** One valid spike of length 6 is [2, 4, 5, 3, 2, 1]. The sequence strictly increases from 2 → 4 → 5 and strictly decreases from 5 → 3 → 2 → 1. Hence, the spike length is 6.

**Example 2:**
> **Input:** arr = [1, 2]
> **Output:** 2

**Example 3:**
> **Input:** arr = [1]
> **Output:** 1

## 推荐算法

**统计不同值，除峰顶外每种数最多用两次**

严格递增和严格递减使每个值在同一侧至多出现一次。取最大值作峰顶，其余值各放一份在上坡，有第二份的再按降序放在下坡，就能达到这个上限。按示例允许一侧只有峰顶。

设元素数为 n，不同值有 d 个。建频次表和排序的平均时间 O(n+d log(d+1))，空间 O(d)。

## 伪代码

```text
统计每种数的出现次数
将不同值按升序排列，取最后一个值作峰顶
数出至少出现两次的不同值有多少个
若峰顶也重复，从这个数量中扣掉 1
返回不同值总数加上扣除后的数量
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int longestSpike(int[] arr) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int num : arr) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        // Sort distinct values
        List<Integer> distinctValues = new ArrayList<>(frequency.keySet());
        Collections.sort(distinctValues);

        // Calculate how many values appear at least twice
        int countAtLeastTwo = 0;
        for (int val : distinctValues) {
            if (frequency.get(val) >= 2) {
                countAtLeastTwo++;
            }
        }

        int distinctCount = distinctValues.size();
        int largest = distinctValues.get(distinctCount - 1);
        boolean largestHasAtLeastTwo = (frequency.get(largest) >= 2);

        // If the largest distinct value can appear twice, we skip it once in the decreasing part
        if (largestHasAtLeastTwo) {
            return distinctCount + (countAtLeastTwo - 1);
        } else {
            return distinctCount + countAtLeastTwo;
        }
     }
}
```

## Signature

```java
public int longestSpike(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [2, 5, 3, 2, 4, 1]
Expected: 6
```

**Case 2**

```
Input:    arr = [1, 2]
Expected: 2
```

**Case 3**

```
Input:    arr = [1]
Expected: 1
```

**Case 4**

```
Input:    arr = [2, 3, 3, 2, 2, 2, 1]
Expected: 4
```

**Case 5**

```
Input:    arr = [2, 2, 2, 2]
Expected: 1
```
