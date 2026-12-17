# Find Median In Large Array

| Field | Value |
| --- | --- |
| Company | Airbnb |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/airbnb/coding-questions/68c2d9081f64f4312b0a3df1/practice?questionId=68c2d9291f64f4312b0a3df2 |

## Problem

*(This question is a variation of the LeetCode question [295. Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

In the world of big data, analysts often work with massive, unsorted datasets. Imagine you are given a very large and **unsorted** array of integers `nums`. Your task is to develop an efficient method to find its **median**.

The median is the middle value in an ordered dataset, which is defined as:
* If the array contains an **odd** number of elements, the median is the single middle element after sorting.
* If the array contains an **even** number of elements, the median is the average of the two middle elements after sorting.

Since the array can be extremely large,  your solution must run in the time complexity of amortized `$$O(N )$$` .

**Constraints:**
* 1 ≤ `nums.length` ≤ `$$10^5$$`
* `$$-2^{31}$$` ≤ `nums[i]` ≤ `$$2^{31} - 1$$`

**Example 1:**
> **Input:** nums = [3, 1, 2, 4, 5]
> **Output:** 3.0
> **Explanation:** The array has 5 elements (an odd number). After sorting, the array becomes [1, 2, 3, 4, 5]. The middle element is at the 3rd position, which is 3.

**Example 2:**
> **Input:** nums = [7, 4, 1, 2]
> **Output:** 3.0

**Example 3:**
> **Input:** nums = [9, 2, 5, 3, 5, 8, 9, 7, 9, 3, 2]
> **Output:** 5.0

## 推荐算法

**二分可能的数值，靠累计个数定位排名**

数组很大时，可以不做排序，直接问“有多少数不超过这个猜测”。若不足 k 个，第 k 小的数一定更大。若刚好有 k 个，就取这些数中的最大值，而不能直接返回猜测值，因为它未必出现在数组中。

设有 n 个数，值域大小为 R。时间 O(n log R)，递归栈空间 O(log R)。对 32 位整数只需有限轮扫描，不复制整个数组。

## 伪代码

```text
奇数长度取正中的一个排名，偶数长度取中间两个排名
寻找第 k 小的数时，在整数值域中取中点：
    扫描数组，统计不大于中点的个数，并记下其中的最大值
    恰好 k 个时返回该最大值
    少于 k 个时只查更大的范围，多于 k 个时把上界缩到该最大值
    上下界相同时返回这个值
一个排名直接返回；两个排名用长整数相加再除以 2.0
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public double findMedian(int[] nums) {
        int len = nums.length;

        if (len % 2 == 1) {
            return (double) search(nums, len / 2 + 1, Integer.MIN_VALUE, Integer.MAX_VALUE);
        } else {
            long first = search(nums, len / 2, Integer.MIN_VALUE, Integer.MAX_VALUE);
            long second = search(nums, len / 2 + 1, Integer.MIN_VALUE, Integer.MAX_VALUE);
            return (double) (first + second) / 2.0;
        }
    }

    // Binary search to find the k-th smallest element in the array.
    private long search(int[] nums, int k, long left, long right) {
        if (left >= right) {
            return left;
        }

        long res = left;
        long mid = left + (right - left) / 2;
        int count = 0;

        // Count elements <= mid and track the maximum among them
        for (int num : nums) {
            if (num <= mid) {
                count++;
                res = Math.max(res, num);
            }
        }

        if (count == k) {
            return res;
        } else if (count < k) {
            return search(nums, k, Math.max(res + 1, mid + 1), right);
        } else {
            return search(nums, k, left, res);
        }
    }
}
```

## Signature

```java
public double findMedian(int[] nums)
```

## Test cases

**Case 1**

```
Input:    nums = [3, 1, 2, 4, 5]
Expected: 3
```

**Case 2**

```
Input:    nums = [7, 4, 1, 2]
Expected: 3
```

**Case 3**

```
Input:    nums = [9, 2, 5, 3, 5, 8, 9, 7, 9, 3, 2]
Expected: 5
```

**Case 4**

```
Input:    nums = [2147483647, -2147483648, 0, 1000000000, -1000000000]
Expected: 0
```

**Case 5**

```
Input:    nums = [1]
Expected: 1
```
