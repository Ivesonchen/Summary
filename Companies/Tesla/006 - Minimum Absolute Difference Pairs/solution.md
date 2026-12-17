# Minimum Absolute Difference Pairs

| Field | Value |
| --- | --- |
| Company | Tesla |
| Difficulty | EASY |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/tesla/coding-questions/69cac65eff3ebde766ced9a4/practice?questionId=69cac664ff3ebde766ced9a5 |

## Problem

*(This question is a variation of the LeetCode question [1200. Minimum Absolute Difference](https://leetcode.com/problems/minimum-absolute-difference/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

In distributed systems, network latency values are monitored to detect closely matched delays. You are given an integer array `latencies` representing a set of observed latency values. Find all pairs of values in the array whose absolute difference equals the **minimum** absolute difference among all possible pairs.

Each pair `[a, b]` must satisfy `a ≤ b`, and the result must be sorted in **ascending** order by the first element of each pair. Pairs are formed from two elements at **different positions**, so duplicate values can yield a pair with zero difference.

**Constraints:**
- 2 ≤ `latencies.length` ≤ 10<sup>5</sup>
- 0 ≤ `latencies[i]` ≤ 10<sup>9</sup>

**Example 1:**
> **Input:** latencies = [4, 2, 6, 8]
> **Output:** [[2, 4], [4, 6], [6, 8]]
> **Explanation:** The minimum absolute difference among all pairs in the array is 2. The pairs that achieve this minimum are [2, 4], [4, 6], and [6, 8], returned in ascending order by their first element.

**Example 2:**
> **Input:** latencies = [3, 7]
> **Output:** [[3, 7]]

**Example 3:**
> **Input:** latencies = [1, 5, 6, 10]
> **Output:** [[5, 6]]

## 推荐算法

**排序后两遍检查相邻差**

有序数组中，跨多个位置的差是若干非负相邻差之和，最小差一定能在相邻位置找到。按测试 5 的约定，连续三个 2 输出两对 [2, 2]，不枚举全部下标组合，也不合并相同值对。

有 n 个数，输出 p 对。排序与扫描时间 O(n log n)，计排序栈的辅助空间 O(log n)，结果空间 O(p)。

## 伪代码

```text
将延迟数组原地升序排列
第一遍遍历相邻元素
    用右值减左值，保留遇到的最小差
第二遍仍按从左到右的顺序查看相邻元素
    差等于最小值时，将这对数按小值在前的顺序追加
直接返回已按首元素升序排列的列表
```

## Solution

```java
import java.util.*;

class Solution {
    public List<List<Integer>> findMinDiffPairs(int[] latencies) {
        Arrays.sort(latencies);

        int minDiff = Integer.MAX_VALUE;
        for (int i = 1; i < latencies.length; i++) {
            minDiff = Math.min(minDiff, latencies[i] - latencies[i - 1]);
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int i = 1; i < latencies.length; i++) {
            if (latencies[i] - latencies[i - 1] == minDiff) {
                result.add(Arrays.asList(latencies[i - 1], latencies[i]));
            }
        }
        return result;
    }
}
```

## Signature

```java
public List<List<Integer>> findMinDiffPairs(int[] latencies)
```

## Test cases

**Case 1**

```
Input:    latencies = [4, 2, 6, 8]
Expected: [[2, 4], [4, 6], [6, 8]]
```

**Case 2**

```
Input:    latencies = [3, 7]
Expected: [[3, 7]]
```

**Case 3**

```
Input:    latencies = [1, 5, 6, 10]
Expected: [[5, 6]]
```

**Case 4**

```
Input:    latencies = [1, 3, 3, 5]
Expected: [[3, 3]]
```

**Case 5**

```
Input:    latencies = [2, 2, 2]
Expected: [[2, 2], [2, 2]]
```

**Case 6**

```
Input:    latencies = [1, 3, 5, 7]
Expected: [[1, 3], [3, 5], [5, 7]]
```

**Case 7**

```
Input:    latencies = [10, 5, 3, 8, 1]
Expected: [[1, 3], [3, 5], [8, 10]]
```

**Case 8**

```
Input:    latencies = [1, 100, 200, 201, 300]
Expected: [[200, 201]]
```
