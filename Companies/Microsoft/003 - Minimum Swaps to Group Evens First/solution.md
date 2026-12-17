# Minimum Swaps to Group Evens First

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | EASY |
| Topics | ARRAY, MATH |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/68f8417bd7ff180d0ab950e5/practice?questionId=68f842c4d7ff180d0ab950eb |

## Problem

*(This question is a variation of the LeetCode question [905. Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an integer array `nums` of length `n`. Rearrange `nums` so that all even numbers appear before all odd numbers. You may swap values at any two distinct indices.

Return the **minimum** number of swaps needed to achieve this arrangement. If the array is already in the required state, return `0`.

**Note:** The relative order of even numbers or odd numbers does not matter, but all evens must be placed before all odds.

**Constraints:**

* 1 ≤ `nums.length` ≤ `$$10^5$$`
* `$$-10^9$$` ≤ `nums[i]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** nums = [3, 2, 4, 1, 5, 6]
> **Output:** 1
> **Explanation:** One swap is sufficient to move all even numbers before odd numbers: Swapping 3 and 2.

**Example 2:**
> **Input:** nums = [2, 4, 6, 1, 3, 5]
> **Output:** 0

**Example 3:**
> **Input:** nums = [1, 3, 5, 2, 4, 6]
> **Output:** 3

## 推荐算法

**先确定偶数区的长度，再数其中错放的奇数**

若有 k 个偶数，最终前 k 个位置必须全是偶数。前段每个奇数都能与后段一个偶数交换，一次恰好修复一对错位。一次交换至多移出一个奇数，所以这个计数也是下界。示例一应交换 3 和 6。

设数组长度为 n。两次扫描的总时间 O(n)，额外空间 O(1)。

## 伪代码

```text
遍历数组，统计能被 2 整除的元素个数 k
把错位数设为 0
只检查下标 0 到 k−1
    若当前数除以 2 的余数非零，错位数加 1
返回错位数，不必修改数组
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int minSwapsToGroupEvens(int[] nums) {
        int n = nums.length;

        // Count number of evens
        int evenCount = 0;
        for (int num : nums) {
            if (num % 2 == 0) {
                evenCount = evenCount + 1;
            }
        }
        // Count mismatches in first evenCount elements (should be all even)
        int mismatch = 0;
        for (int i = 0; i < evenCount; i++) {
            if (nums[i] % 2 != 0) {
                mismatch = mismatch + 1;
            }
        }

        return mismatch;
    }
}
```

## Signature

```java
public int minSwapsToGroupEvens(int[] nums)
```

## Test cases

**Case 1**

```
Input:    nums = [3, 2, 4, 1, 5, 6]
Expected: 1
```

**Case 2**

```
Input:    nums = [2, 4, 6, 1, 3, 5]
Expected: 0
```

**Case 3**

```
Input:    nums = [1, 3, 5, 2, 4, 6]
Expected: 3
```

**Case 4**

```
Input:    nums = [1, 1, 1, 1, 1, 2, 2, 2, 2, 2]
Expected: 5
```

**Case 5**

```
Input:    nums = []
Expected: 0
```

**Case 6**

```
Input:    nums = [2, 4, 8, 10]
Expected: 0
```

**Case 7**

```
Input:    nums = [3]
Expected: 0
```

**Case 8**

```
Input:    nums = [-4, -2, -6, -8]
Expected: 0
```

**Case 9**

```
Input:    nums = [-1, -2, -3, -4]
Expected: 1
```

**Case 10**

```
Input:    nums = [-3, -5, -2, -4, -7]
Expected: 2
```
