# Optimal Stock Price Subsequence

| Field | Value |
| --- | --- |
| Company | Point72 |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/point72/coding-questions/6a513e88665efda9311f609c/practice?questionId=6a513eaa665efda9311f609d |

## Problem

*(This question is a variation of the LeetCode question [2926. Maximum Balanced Subsequence Sum](https://leetcode.com/problems/maximum-balanced-subsequence-sum/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given an integer array `stockPrice` of length `n` where `stockPrice[i]` is the closing price of a stock on day `i`. A subsequence is an ordered subset of array elements maintaining the original index order.

A subsequence of `stockPrice` is called **balanced** if for every pair of consecutive chosen indices `i < j`, it satisfies `stockPrice[j] + j  ≥  stockPrice[i] + i`

Return the **maximum** sum of a balanced subsequence. A single element is always balanced.

**Constraints:**
- 1 ≤ `n` ≤ 10<sup>5</sup>
- 1 ≤ `stockPrice[i]` ≤ 10<sup>4</sup>

**Example 1:**
> **Input:** stockPrice = [5, 1, 8, 7, 3]
> **Output:** 20
> **Explanation:** Check the balance condition `stockPrice[j] + j ≥ stockPrice[i] + i` for each consecutive pair in the chosen subsequence indices [0, 2, 3]:
> - Pair (0, 2): 8 + 2 = 10 ≥ 5 + 0 = 5
> - Pair (2, 3): 7 + 3 = 10 ≥ 8 + 2 = 10
>
> The subsequence sum 5 + 8 + 7 = 20 is the maximum achievable.

**Example 2:**
> **Input:** stockPrice = [3, 2, 8, 7]
> **Output:** 20

**Example 3:**
> **Input:** stockPrice = [1, 100, 2, 3]
> **Output:** 101

## 推荐算法

**按日期做动态规划，用树状数组查前缀最大和**

把当天价格加上下标作为排序键，平衡条件就变成选出的键不下降。固定今天为末项时，只需知道此前键不大于今天的最大子序列和。把键压成排名后，树状数组能在同一次前缀查询中考虑所有合法前驱，包括相等的键。

设有 n 天。排序、查询和更新共用时间 O(n log n)，键表与树状数组占空间 O(n)。

## 伪代码

```text
为每一天算出键「价格 + 下标」，将所有键排序去重，排名从 1 开始
让树状数组保存各段排名内的最大和，初值均为 0
按原来的日期顺序逐天决定以当天结尾的最优值
    二分找到当天键的排名 r
    查询排名 1 到 r 的最大和，没有前驱就取 0
    给这个和加上当天价格，得到以今天结尾的最大和
    用新和更新树状数组中覆盖 r 的各段最大值，同时更新全局最大值
返回全局最大值
```

## Solution

```java
import java.util.*;

class Solution {
    public int getMaximumScore(int[] stockPrice) {
        int n = stockPrice.length;
        int[] keys = new int[n];

        for (int i = 0; i < n; i++) {
            keys[i] = stockPrice[i] + i;
        }

        // Coordinate compress key values.
        int[] sorted = keys.clone();
        Arrays.sort(sorted);

        int unique = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[unique++] = sorted[i];
            }
        }

        int[] uniqueKeys = Arrays.copyOf(sorted, unique);

        // Stores the best DP value for each compressed key prefix.
        int[] bit = new int[unique + 1];
        int ans = 0;

        for (int i = 0; i < n; i++) {
            int compressedKey = Arrays.binarySearch(uniqueKeys, keys[i]) + 1;
            int bestPrev = query(bit, compressedKey);
            int dp = bestPrev + stockPrice[i];

            update(bit, compressedKey, dp);
            ans = Math.max(ans, dp);
        }

        return ans;
    }

    private int query(int[] bit, int index) {
        int best = 0;

        while (index > 0) {
            best = Math.max(best, bit[index]);
            index -= index & -index;
        }

        return best;
    }

    private void update(int[] bit, int index, int value) {
        while (index < bit.length) {
            bit[index] = Math.max(bit[index], value);
            index += index & -index;
        }
    }
}
```

## Signature

```java
public int getMaximumScore(int[] stockPrice)
```

## Test cases

**Case 1**

```
Input:    stockPrice = [5, 1, 8, 7, 3]
Expected: 20
```

**Case 2**

```
Input:    stockPrice = [3, 2, 8, 7]
Expected: 20
```

**Case 3**

```
Input:    stockPrice = [1, 100, 2, 3]
Expected: 101
```

**Case 4**

```
Input:    stockPrice = [5, 4, 1, 3]
Expected: 12
```

**Case 5**

```
Input:    stockPrice = [5, 4, 3, 2, 1]
Expected: 15
```

**Case 6**

```
Input:    stockPrice = [42]
Expected: 42
```

**Case 7**

```
Input:    stockPrice = [8, 6, 4, 2]
Expected: 8
```
