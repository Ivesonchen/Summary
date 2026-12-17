# Minimum Variant Conversion

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | GREEDY, SLIDING_WINDOW |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/6a330b946849fecc81440a20/practice?questionId=6a330b986849fecc81440a21 |

## Problem

A factory tracks two variants of a product: variant A (`0`) and variant B (`1`). You are given a binary array `product` of length `n` and a positive integer `k`.

In a single operation, you:
1. Choose a contiguous subarray of exactly `k` elements at indices `[l, r]` (where `r - l + 1 = k`).
2. Pay a cost equal to the **current sum** of all elements in `product[l..r]`.
3. Choose any index in `[l, r]` where the element is `1` and set it to `0`.

Return the **minimum total cost** to convert every `1` to `0`. It is guaranteed that all `1`s can always be converted to `0`s.

**Constraints:**
- 1 ≤ `n` ≤ `$$10^4$$`
- 1 ≤ `k` ≤ `n`
- `product[i]` is `0` or `1`

**Example 1:**
> **Input:** product = [0, 1, 0, 1, 0], k = 3
> **Output:** 2
> **Explanation:** The minimal conversion is achieved as follows:
> - Operation 1: Choose window [0, 2] (current values [0, 1, 0]), cost = 0 + 1 + 0 = 1. Flip `product[1]` to 0. Array becomes [0, 0, 0, 1, 0].
> - Operation 2: Choose window [2, 4] (current values [0, 1, 0]), cost = 0 + 1 + 0 = 1. Flip `product[3]` to 0. Array becomes [0, 0, 0, 0, 0].
> - Total cost = 1 + 1 = 2.

**Example 2:**
> **Input:** product = [1, 1, 1, 1, 1], k = 3
> **Output:** 8

**Example 3:**
> **Input:** product = [1, 0, 1], k = 2
> **Output:** 2

## 推荐算法

**先清空含 1 最少的窗口，再从空窗口向两侧扩展**

设所有长 k 的窗口中最少有 m 个 1。每改掉一个 1，任意窗口的费用最多下降一。所以前 m 步至少付出 m、m−1、…、1，其余每步至少付 1。反复选择最便宜的初始窗口就能达到前半段下界。之后让空窗口每次平移一格，遇到新进入的 1 只要花 1，左右两边都能这样清完。

时间 O(n)，额外空间 O(1)。只求最小费用，不必真的执行每次修改。

## 伪代码

```text
统计第一个长度为 k 的窗口中的 1，把它作为当前最低数 m
同时记录目前读过的 1 的总数
每向右移动一格，减去移出的值、加上移入的值，并更新 m 和总数
清空最便宜窗口的代价 ← m × (m + 1) ÷ 2
其余每个 1 只需付一次单位费用
返回上述代价加上「总数 − m」
```

## Solution

```java
class Solution {
    public int minConversionCost(int[] product, int k) {
        int window = 0;
        for (int i = 0; i < k; i++) window += product[i];
        int total = window, minimum = window;
        for (int i = k; i < product.length; i++) {
            total += product[i];
            window += product[i] - product[i - k];
            minimum = Math.min(minimum, window);
        }
        return minimum * (minimum + 1) / 2 + total - minimum;
    }
}
```

## Signature

```java
public int minConversionCost(int[] product, int k)
```

## Test cases

**Case 1**

```
Input:    product = [0, 1, 0, 1, 0]
Input:    k = 3
Expected: 2
```

**Case 2**

```
Input:    product = [1, 1, 1, 1, 1]
Input:    k = 3
Expected: 8
```

**Case 3**

```
Input:    product = [1, 0, 1]
Input:    k = 2
Expected: 2
```

**Case 4**

```
Input:    product = [0, 1, 1, 0, 1]
Input:    k = 3
Expected: 4
```

**Case 5**

```
Input:    product = [1, 1, 0, 1, 1]
Input:    k = 4
Expected: 7
```

**Case 6**

```
Input:    product = [1, 0, 1, 1]
Input:    k = 4
Expected: 6
```

**Case 7**

```
Input:    product = [0, 0, 0]
Input:    k = 2
Expected: 0
```

**Case 8**

```
Input:    product = [1]
Input:    k = 1
Expected: 1
```
