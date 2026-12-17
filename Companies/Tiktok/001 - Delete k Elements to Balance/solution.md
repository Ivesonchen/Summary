# Delete k Elements to Balance

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW, MATH |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/6867207da2d59460201f2cad/practice?questionId=68672293a2d59460201f2cae |

## Problem

You are given an integer array `nums` of length `n` and an integer `k`. Your task is to remove exactly `k` consecutive elements from `nums` so that the resulting array is **balanced**, which means the sum of values at even indices equals the sum of values at odd indices.

Return the **smallest** starting index of such a `k`-length consecutive elements to delete, or `-1` if no valid removal exists.

**Constraints:**

* 1 ≤ k ≤ n ≤ 10<sup>5</sup>
* –10<sup>9</sup> ≤ `nums[i]` ≤ 10<sup>9</sup>

**Example 1:**

> **Input:** nums = \[2, 1, 6, 4], k = 1
> **Output:** 1
> **Explanation:** Remove the element at index 1 (value 1), resulting in \[2, 6, 4], where even indices (0, 2) sum is 2 + 4 = 6, odd indices (1) sum is 6

**Example 2:**

> **Input:** nums = \[1, 1, 1, 1, 1, 1], k = 2
> **Output:** 0

**Example 3:**

> **Input:** nums = \[1, 2, 3], k = 1
> **Output:** -1

## 推荐算法

**分奇偶下标做前缀和，枚举删除区间**

删除长度为 k 的一段后，左侧下标不动，右侧下标统一减 k。只有 k 为奇数时右侧的奇偶身份才会交换。用两份前缀和就能在常数时间内算出每次删除后的两侧贡献。

数组长度 n。建表与枚举总时间 O(n)，两份长整数前缀和占空间 O(n)。

## 伪代码

```text
建立偶数位和奇数位两张前缀表，第 i 项只统计原数组前 i 个元素
按起点 s 从 0 到 n − k 枚举要删的半开区间 [s, s + k)
    从两张表的第 s 项取出左侧偶数位和、奇数位和
    用各自总和减第 s + k 项，得到原右侧的两种和
    若 k 为奇数，交换右侧的两个和
    将两侧偶数位和相加，若等于两侧奇数位和之和，立即返回 s
没有平衡方案时返回 -1
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int findSmallestIndex(int[] nums, int k) {
        int n = nums.length;

        // Build prefix sums for even and odd indices
        long[] evenPref = new long[n + 1];
        long[] oddPref = new long[n + 1];

        for (int i = 0; i < n; i++) {
            evenPref[i + 1] = evenPref[i];
            oddPref[i + 1] = oddPref[i];

            if (i % 2 == 0) {
                evenPref[i + 1] += nums[i];
            } else {
                oddPref[i + 1] += nums[i];
            }
        }

        // Total sums
        long totalEven = evenPref[n];
        long totalOdd = oddPref[n];

        // Try each possible starting position for removal
        for (int start = 0; start <= n - k; start++) {
            int end = start + k - 1;

            // Before-removal sums
            long evenBefore = evenPref[start];
            long oddBefore = oddPref[start];

            // After-removal sums (suffix from end+1 to n-1)
            long evenSuffix = totalEven - evenPref[end + 1];
            long oddSuffix = totalOdd - oddPref[end + 1];

            // If k is odd, suffix elements flip parity
            if (k % 2 == 1) {
                long tmp = evenSuffix;
                evenSuffix = oddSuffix;
                oddSuffix = tmp;
            }

            // Combine before and after sums
            long finalEven = evenBefore + evenSuffix;
            long finalOdd = oddBefore + oddSuffix;

            if (finalEven == finalOdd) {
                return start;
            }
        }

        return -1;
    }
}
```

## Signature

```java
public int findSmallestIndex(int[] nums, int k)
```

## Test cases

**Case 1**

```
Input:    nums = [2, 1, 6, 4]
Input:    k = 1
Expected: 1
```

**Case 2**

```
Input:    nums = [3, 7, 2, 8, 1, 6, 4, 5]
Input:    k = 3
Expected: -1
```

**Case 3**

```
Input:    nums = [4, 2, 2, 2, 2, 2]
Input:    k = 2
Expected: 0
```

**Case 4**

```
Input:    nums = [1, 5, 3, 9, 2, 6, 4, 8, 1, 3]
Input:    k = 4
Expected: -1
```

**Case 5**

```
Input:    nums = [1, 3, 2, 2, 3, 1]
Input:    k = 2
Expected: 2
```
