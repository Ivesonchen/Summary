# Longest Consecutive Segment After Insertions

| Field | Value |
| --- | --- |
| Company | Capital_one |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | OA |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/capital_one/coding-questions/69a351856e73e4abccc9bf80/practice?questionId=69a351986e73e4abccc9bf81 |

## Problem

You are monitoring the building density in a district of houses. The district is represented as a number line, where a house can be built at each integer point. Initially, there are no houses in the district.

You are given an array of integers `queries` representing the locations of new houses in the order in which they will be built. A house can only be built at a point if **at least** one of its neighboring points is **not** already occupied. After each house is built, find the **longest** segment of contiguous houses in the district.

Return an array of integers representing the longest segment of contiguous houses after each house from `queries` is built. It is guaranteed that all house locations in `queries` are **unique** and no house is built at a point where **both** left and right adjacent points are already occupied.

**Constraints:**
- 1 ≤ `queries.length` ≤ `$$10^5$$`
- `$$-10^9$$` ≤ `queries[i]` ≤ `$$10^9$$`
- All values in `queries` are unique

**Example 1:**
> **Input:** queries = [2, 1, 3]
> **Output:** [1, 2, 3]
> **Explanation:**
> - After building at position 2, there is one house, so the longest segment is 1.
> - After building at position 1, positions 1 and 2 are contiguous, giving a segment of length 2.
> - After building at position 3, positions 1, 2, and 3 are all contiguous, giving a segment of length 3.

**Example 2:**
> **Input:** queries = [5]
> **Output:** [1]

**Example 3:**
> **Input:** queries = [1, 5, 10]
> **Output:** [1, 1, 1]

## 推荐算法

**在连续段两端记录长度，插入时只查相邻位置**

新位置 x 原来是空的，所以若 x−1 已有房子，它一定是左段的右端点；右边同理。只需读这两个端点的长度就能确定新段的边界。内部位置即使保留旧长度，也不会被下一次合法插入当成端点。

插入次数 n。每次只做常数次哈希操作，总平均时间 O(n)，端点表和结果数组共占空间 O(n)。

## 伪代码

```text
准备空长度表，全局最长长度设为 0
依次在位置 x 建房
    查 x−1 和 x+1 的长度 L、R，缺失时按 0 计
    令新段长度为 L + 1 + R
    把新长度记到两端 x−L、x+R 以及 x 自身
    更新全局最长长度，并记录为本次插入的答案
按插入顺序返回答案数组
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int[] longestConsecutiveSegmentAfterInsertions(int[] queries) {
        int n = queries.length;
        int[] result = new int[n];
        Map<Integer, Integer> segLen = new HashMap<>();
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            int pos = queries[i];

            // get lengths of adjacent segments
            int left = segLen.getOrDefault(pos - 1, 0);
            int right = segLen.getOrDefault(pos + 1, 0);
            int total = left + 1 + right;

            // update boundary endpoints of the merged segment
            segLen.put(pos - left, total);
            segLen.put(pos + right, total);
            segLen.put(pos, total);

            maxLen = Math.max(maxLen, total);
            result[i] = maxLen;
        }

        return result;
    }
}
```

## Signature

```java
public int[] longestConsecutiveSegmentAfterInsertions(int[] queries)
```

## Test cases

**Case 1**

```
Input:    queries = [2, 1, 3]
Expected: [1, 2, 3]
```

**Case 2**

```
Input:    queries = [5]
Expected: [1]
```

**Case 3**

```
Input:    queries = [1, 5, 10]
Expected: [1, 1, 1]
```

**Case 4**

```
Input:    queries = [5, 6, 10, 11, 7, 12]
Expected: [1, 2, 2, 2, 3, 3]
```

**Case 5**

```
Input:    queries = [10, 12, 11, 5, 7, 6]
Expected: [1, 1, 3, 3, 3, 3]
```

**Case 6**

```
Input:    queries = [-1, 0, -2]
Expected: [1, 2, 3]
```

**Case 7**

```
Input:    queries = [100, 101, 102, 103, 104]
Expected: [1, 2, 3, 4, 5]
```
