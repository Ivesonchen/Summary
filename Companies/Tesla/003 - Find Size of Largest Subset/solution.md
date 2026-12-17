# Find Size of Largest Subset

| Field | Value |
| --- | --- |
| Company | Tesla |
| Difficulty | MEDIUM |
| Topics | BIT_MANIPULATION |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/tesla/coding-questions/69e517faad1522fdaff14d5e/practice?questionId=69e51800ad1522fdaff14d5f |

## Problem

Given an array `arr` of positive integers, find the **maximum** number of elements you can choose such that the bitwise `AND` of all chosen elements is greater than `0`. The chosen elements do not need to be contiguous in the original array.

Return the size of the largest valid subset.

**Constraints:**

* 1 ≤ `arr.length` ≤ 10<sup>5</sup>
* 1 ≤ `arr[i]` ≤ 10<sup>9</sup>

**Example 1:**

> **Input:** arr = [7, 13, 8, 2, 3]
> **Output:** 3
> **Explanation:** One valid subset of size 3 is {7, 2, 3}, because 7 & 2 & 3 = 2, which is greater than 0. Another valid subset is {7, 13, 3}, because 7 & 13 & 3 = 1. No subset of size 4 or 5 has a positive bitwise AND, so the largest valid subset has size 3.

**Example 2:**
> **Input:** arr = [10, 14, 6, 1]
> **Output:** 3

**Example 3:**
> **Input:** arr = [1, 2, 4, 8]
> **Output:** 1

## 推荐算法

**按二进制位统计能共同保留该位的元素数**

若一组数按位与后大于零，至少有一位在组内每个数中都是 1。反过来，把有同一位为 1 的数全部选上，该位一定能留下。因此取各位计数的最大值就能得到最优解。

数组长度 n，检查 31 个非符号位。时间 O(31n) 即 O(n)，额外空间 O(31) 即 O(1)。

## 伪代码

```text
给第 0 至 30 位各设一个从 0 开始的计数器
逐个查看数组中的正整数
    依次检查它的每个二进制位
        若该位为 1，就给对应计数器加一
找出 31 个计数器中的最大值，作为可选元素数返回
```

## Solution

```java
class Solution {
    public int findLargestSubsetSize(int[] arr) {
        int[] bitCount = new int[31];

        for (int num : arr) {
            for (int i = 0; i < 31; i++) {
                if ((num & (1 << i)) != 0) {
                    bitCount[i]++;
                }
            }
        }

        int maxSize = 0;
        for (int count : bitCount) {
            if (count > maxSize) {
                maxSize = count;
            }
        }

        return maxSize;
    }
}
```

## Signature

```java
public int findLargestSubsetSize(int[] arr)
```

## Test cases

**Case 1**

```
Input:    arr = [7, 13, 8, 2, 3]
Expected: 3
```

**Case 2**

```
Input:    arr = [10, 14, 6, 1]
Expected: 3
```

**Case 3**

```
Input:    arr = [1, 2, 4, 8]
Expected: 1
```

**Case 4**

```
Input:    arr = [6, 6, 6, 6]
Expected: 4
```

**Case 5**

```
Input:    arr = [536870912, 536870913, 536870914]
Expected: 3
```

**Case 6**

```
Input:    arr = [5, 5, 7, 3]
Expected: 4
```

**Case 7**

```
Input:    arr = [42]
Expected: 1
```

**Case 8**

```
Input:    arr = [12, 10, 8, 3]
Expected: 3
```
