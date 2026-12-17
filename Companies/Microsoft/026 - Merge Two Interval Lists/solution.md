# Merge Two Interval Lists

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | TWO_POINTER |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/67df682a06b62d81733ab892/practice?questionId=67df6ae706b62d81733ab893 |

## Problem

*(This question is a variation of the LeetCode question [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given two lists of intervals, where each interval is represented as a two-element array `[start, end]`. Each list contains non-overlapping intervals that are **sorted** by their start times.

You are asked to merge these two lists into a single list of non-overlapping intervals. If intervals from different lists overlap, they should be combined into a single continuous interval.

**Constraints:**
- Both lists are sorted in non-descending order by the start time.
- There is no overlap within each individual list.

**Example 1:**
> **Input:** list1 = [[1, 5], [10, 14], [16, 18]], list2 = [[2, 6], [8, 10], [11, 20]]
> **Output:** [[1, 6], [8, 20]]
> **Explanation:** The intervals [1, 5] and [2, 6] are merged into [1, 6], while the remaining intervals combine to [8, 20].

**Example 2:**
> **Input:** list1 = [[0, 2], [5, 10], [13, 23], [24, 25]], list2 = [[1, 5], [8, 12], [15, 24], [25, 26]]
> **Output:** [[0, 12], [13, 26]]

**Example 3:**
> **Input:** list1 = [[0, 10]], list2 = [[20, 100]]
> **Output:** [[0, 10], [20, 100]]

## 推荐算法

**用双指针按起点归并，同时合并结果末段**

两份列表已经各自有序，每次从两个表头取起点较小的一段，就能按全局顺序处理。新段最多只会与结果的最后一段相交。端点相等也合并，右端取较大值可避免被包含的小段缩短结果。

两表分别有 m、n 段。时间 O(m + n)，结果列表和返回数组共占 O(m + n) 空间。Java 复用原区间数组，可能改写其右端点。

## 伪代码

```text
两个指针分别指向各表开头，结果列表初始为空
只要还有未处理的区间
    从未耗尽的表头取起点较小的区间，起点相同时取第二表，移动对应指针
    若结果为空，或新区间的起点大于末段终点，就追加新区间
    否则将末段终点更新为两个终点中的较大值
把结果列表转成二维数组返回
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int[][] mergeLists(int[][] list1, int[][] list2) {
        int i = 0, j = 0;
        List<int[]> result = new ArrayList<>();

        // Process both lists until all elements are processed
        while (i < list1.length || j < list2.length) {
            int[] curr;

            // Determine which list to take the next interval from
            if (i == list1.length) {
                curr = list2[j];
                j++;
            } else if (j == list2.length) {
                curr = list1[i];
                i++;
            } else if (list1[i][0] < list2[j][0]) {
                curr = list1[i];
                i++;
            } else {
                curr = list2[j];
                j++;
            }

            // Merge the current interval with the last interval in the result if they overlap
            if (!result.isEmpty() && result.get(result.size() - 1)[1] >= curr[0]) {
                int[] lastMerged = result.get(result.size() - 1);
                lastMerged[1] = Math.max(lastMerged[1], curr[1]);
            } else {
                result.add(curr);
            }
        }

        return result.toArray(new int[result.size()][]);
    }

}
```

## Signature

```java
public int[][] mergeLists(int[][] list1, int[][] list2)
```

## Test cases

**Case 1**

```
Input:    list1 = [[1, 5], [10, 14], [16, 18]]
Input:    list2 = [[2, 6], [8, 10], [11, 20]]
Expected: [[1, 6], [8, 20]]
```

**Case 2**

```
Input:    list1 = [[0, 2], [5, 10], [13, 23], [24, 25]]
Input:    list2 = [[1, 5], [8, 12], [15, 24], [25, 26]]
Expected: [[0, 12], [13, 26]]
```

**Case 3**

```
Input:    list1 = [[0, 10]]
Input:    list2 = [[20, 100]]
Expected: [[0, 10], [20, 100]]
```

**Case 4**

```
Input:    list1 = [[1, 3], [15, 18]]
Input:    list2 = [[2, 6], [8, 10]]
Expected: [[1, 6], [8, 10], [15, 18]]
```

**Case 5**

```
Input:    list1 = [[1, 2], [3, 4], [6, 7]]
Input:    list2 = [[2, 3], [3, 4], [4, 5]]
Expected: [[1, 5], [6, 7]]
```
