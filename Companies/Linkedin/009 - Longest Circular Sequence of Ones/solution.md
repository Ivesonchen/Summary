# Longest Circular Sequence of Ones

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/688baabb3867670cfb894156/practice?questionId=688baac33867670cfb894157 |

## Problem

*(This question is a variation of the LeetCode question [1004. Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/). If you haven't completed that question yet, it is recommended to solve it first.)*

A network engineer is monitoring a circular buffer of packet success indicators. Each element in the buffer is either a **1** (success) or a **0** (failure). Given a binary array `nums` arranged **circularly**, you may flip **at most** `k` **0**s into **1**s.

Return the **maximum** number of consecutive ones obtainable in the circular array after up to `k` flips.

**Constraints:**

* `$$1$$` ≤ `nums.length` ≤ `$$10^5$$`
* `$$0$$` ≤ `k` ≤ `nums.length`
* `nums[i]` is either 0 or 1.

**Example 1:**

> **Input:** nums = \[1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0], k = 2
> **Output:** 9
> **Explanation:** Flipping the zeros at index 5 and 10 gives [1, 1, 1, 0, 0, **1**, 1, 1, 1, 1, **1**], yielding nine consecutive ones from index 5 to index 10, and index 0 to index 2.

**Example 2:**

> **Input:** nums = \[0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1], k = 3
> **Output:** 10

**Example 3:**

> **Input:** nums = \[1, 0, 1, 1, 0], k = 1
> **Output:** 4

## 推荐算法

**把数组接成两份，在滑动窗口里限制零的个数**

跨过首尾的连续段，在两份相接的数组里会成为普通连续段。窗口里的零就是需要翻转的次数。不能重复计算同一个原位置，所以只记录不超过一圈的长度。窗口每步至多增长一格，超过一圈前一定记录过整圈。

原数组长 n。两个指针都只向右移动，时间 O(n)，拼接数组需要 O(n) 空间。

## 伪代码

```text
空数组返回 0，若 k 至少为 n 则直接返回 n
把两份数组首尾相接，从空窗口和零次翻转开始
右端逐格扩展，读到 0 就增加窗口内的零数
    当零数超过 k 时不断右移左端，移走 0 时扣掉一次
    若当前长度不超过 n，用它更新最长记录
返回最长长度，允许一次也不翻转
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        if (n == 0)
            return 0;
        if (k >= n)
            return n;

        int[] doubled = new int[2 * n];
        for (int i = 0; i < n; i++) {
            doubled[i] = nums[i];
            doubled[i + n] = nums[i];
        }

        // Use sliding window on doubled array
        int maxLen = 0;
        int left = 0;
        int zeros = 0;

        for (int right = 0; right < doubled.length; right++) {
            // Expand window by including right element
            if (doubled[right] == 0) {
                zeros++;
            }

            // Contract window while we have too many zeros
            while (zeros > k) {
                if (doubled[left] == 0) {
                    zeros--;
                }
                left++;
            }

            // Update max length, but cap at original array length
            int currentLen = right - left + 1;
            if (currentLen <= n) {
                maxLen = Math.max(maxLen, currentLen);
            }
        }

        return maxLen;
    }
}
```

## Signature

```java
public int longestOnes(int[] nums, int k)
```

## Test cases

**Case 1**

```
Input:    nums = [1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0]
Input:    k = 2
Expected: 9
```

**Case 2**

```
Input:    nums = [0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1]
Input:    k = 3
Expected: 10
```

**Case 3**

```
Input:    nums = [1, 0, 1, 1, 0]
Input:    k = 1
Expected: 4
```

**Case 4**

```
Input:    nums = [0, 0, 0, 0, 0]
Input:    k = 2
Expected: 2
```

**Case 5**

```
Input:    nums = [1, 1, 1, 1, 1]
Input:    k = 2
Expected: 5
```

**Case 6**

```
Input:    nums = [0, 1, 1, 0, 0, 1, 1, 1, 0, 1]
Input:    k = 3
Expected: 9
```

**Case 7**

```
Input:    nums = [0, 0, 1, 0, 1]
Input:    k = 5
Expected: 5
```

**Case 8**

```
Input:    nums = [1, 1, 0, 1, 1, 1]
Input:    k = 0
Expected: 5
```
