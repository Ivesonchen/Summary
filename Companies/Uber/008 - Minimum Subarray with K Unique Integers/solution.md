# Minimum Subarray with K Unique Integers

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | EASY |
| Topics | SLIDING_WINDOW |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69e93d76fbaf3da6418286c8/practice?questionId=69e93d83fbaf3da6418286c9 |

## Problem

*(This question is a variation of the LeetCode question [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given an array `arr` of `n` positive integers and an integer `k`, a subarray is considered good if it contains **at least** `k` **distinct** integers. Find the **minimum** length of a good subarray. If no good subarray exists, return `-1`.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^5$$`
- 1 ≤ `arr[i]` ≤ `$$10^6$$`
- 1 ≤ `k` ≤ `n`

**Example 1:**
> **Input:** arr = [2, 2, 1, 1, 3], k = 3
> **Output:** 4
> **Explanation:** The subarrays containing at least 3 distinct integers are [2, 2, 1, 1, 3] (length 5) and [2, 1, 1, 3] (length 4), both containing {1, 2, 3}. The minimum length is 4.

**Example 2:**
> **Input:** arr = [1, 2, 3], k = 2
> **Output:** 2

**Example 3:**
> **Input:** arr = [1, 1, 1, 1], k = 2
> **Output:** -1

## 推荐算法

**用频次表维护滑动窗口，达标后尽量缩短**

固定右端点时，左端向右移动只会减少或保持不同整数的种数。只要仍有至少 k 种，就能更新最短长度并尝试去掉左端。某个值的最后一次出现离开窗口时，种数才会减少。

数组长 n。两端各移动至多 n 次，平均时间 O(n)，频次表空间 O(k)。

## 伪代码

```text
令窗口左端为 0，频次表为空，最短长度为无穷大
依次扩展右端，把新元素的频次加一
    只要频次表中至少有 k 个键就继续收缩
        用当前窗口长度更新最短值
        将左端值的频次减一，若归零就删除这个键
        左端前进一格
若最短值从未更新则返回 -1，否则返回最短长度
```

## Solution

```java
import java.util.*;

class Solution {
    public int findMinimumLengthSubarray(int[] arr, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int minLen = Integer.MAX_VALUE;

        for (int right = 0; right < arr.length; right++) {
            freq.put(arr[right], freq.getOrDefault(arr[right], 0) + 1);

            while (freq.size() >= k) {
                minLen = Math.min(minLen, right - left + 1);

                int leftVal = arr[left];
                int remaining = freq.get(leftVal) - 1;
                if (remaining == 0) {
                    freq.remove(leftVal);
                } else {
                    freq.put(leftVal, remaining);
                }
                left = left + 1;
            }
        }

        return minLen == Integer.MAX_VALUE ? -1 : minLen;
    }

}
```

## Signature

```java
public int findMinimumLengthSubarray(int[] arr, int k)
```

## Test cases

**Case 1**

```
Input:    arr = [2, 2, 1, 1, 3]
Input:    k = 3
Expected: 4
```

**Case 2**

```
Input:    arr = [1, 2, 3]
Input:    k = 2
Expected: 2
```

**Case 3**

```
Input:    arr = [1, 1, 1, 1]
Input:    k = 2
Expected: -1
```

**Case 4**

```
Input:    arr = [5, 3, 2]
Input:    k = 1
Expected: 1
```

**Case 5**

```
Input:    arr = [1, 2, 3, 4, 5]
Input:    k = 5
Expected: 5
```

**Case 6**

```
Input:    arr = [1, 1, 2, 3]
Input:    k = 3
Expected: 3
```

**Case 7**

```
Input:    arr = [4, 3, 1, 2]
Input:    k = 4
Expected: 4
```

**Case 8**

```
Input:    arr = [1, 1, 1, 2, 3]
Input:    k = 3
Expected: 3
```
