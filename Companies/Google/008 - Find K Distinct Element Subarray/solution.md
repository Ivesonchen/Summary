# Find K Distinct Element Subarray

| Field | Value |
| --- | --- |
| Company | Google |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/google/coding-questions/69f131a496981f58ae1f7653/practice?questionId=69f131b096981f58ae1f7654 |

## Problem

*(This question is a variation of the LeetCode question [992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an integer array `arr` and an integer `k`, a subarray is called **good** if it contains **at least** `k` **distinct** integers. Return the length of the **shortest** good subarray. If no good subarray exists, return `-1`.

**Constraints:**
- 1 ≤ `arr.length` ≤ `$$10^5$$`
- 1 ≤ `arr[i]` ≤ `$$10^5$$`
- 1 ≤ `k` ≤ `arr.length`

**Example 1:**
> **Input:** arr = [1, 2, 1, 2, 3], k = 2
> **Output:** 2
> **Explanation:** The subarray [1, 2] (indices 0 to 1) contains 2 distinct integers and is the shortest such subarray.

**Example 2:**
> **Input:** arr = [1, 2], k = 2
> **Output:** 2

**Example 3:**
> **Input:** arr = [7, 7, 1, 1, 2, 2, 3, 3, 4, 4, 2, 5], k = 5
> **Output:** 8

## 推荐算法

**用频次表维护至少含 k 种整数的最短窗口**

频次表只保留窗口内仍出现的整数，所以键的个数就是种类数。固定右端后，只要种类够就可以尝试缩短窗口。每次移走左端前已记下当前长度，以后再延长同一起点不会更短。

数组长 n。两端各移动至多 n 次，平均时间 O(n)，频次表最多有 k 个键，空间 O(k)。

## 伪代码

```text
从空窗口开始，左端放在下标 0，最短长度暂未找到
右端逐个读入整数，增加它在窗口中的次数
    只要频次表里至少有 k 个键
        用右端减左端再加一，更新最短长度
        将左端整数的次数减一，若归零就删掉这个键
        左端右移一格
返回最短长度，从未达标则返回 -1
```

## Solution

```java
import java.util.*;

class Solution {
    public int shortestSubarrayWithKDistinct(int[] arr, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        int left = 0;
        int best = Integer.MAX_VALUE;

        for (int right = 0; right < arr.length; right++) {
            count.put(arr[right], count.getOrDefault(arr[right], 0) + 1);

            // Shrink from the left whenever the window meets the requirement.
            while (count.size() >= k) {
                best = Math.min(best, right - left + 1);
                int leftVal = arr[left];
                int leftCount = count.get(leftVal) - 1;
                if (leftCount == 0) {
                    count.remove(leftVal);
                } else {
                    count.put(leftVal, leftCount);
                }
                left = left + 1;
            }
        }

        return best == Integer.MAX_VALUE ? -1 : best;
    }

}
```

## Signature

```java
public int shortestSubarrayWithKDistinct(int[] arr, int k)
```

## Test cases

**Case 1**

```
Input:    arr = [1, 2, 1, 2, 3]
Input:    k = 2
Expected: 2
```

**Case 2**

```
Input:    arr = [1, 2]
Input:    k = 2
Expected: 2
```

**Case 3**

```
Input:    arr = [7, 7, 1, 1, 2, 2, 3, 3, 4, 4, 2, 5]
Input:    k = 5
Expected: 8
```

**Case 4**

```
Input:    arr = [1, 1, 1, 2, 3]
Input:    k = 3
Expected: 3
```

**Case 5**

```
Input:    arr = [1, 1, 1]
Input:    k = 2
Expected: -1
```

**Case 6**

```
Input:    arr = [1, 2, 1, 2]
Input:    k = 3
Expected: -1
```

**Case 7**

```
Input:    arr = [5]
Input:    k = 1
Expected: 1
```

**Case 8**

```
Input:    arr = [3, 3, 3, 3]
Input:    k = 1
Expected: 1
```
