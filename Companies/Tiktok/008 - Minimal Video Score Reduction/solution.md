# Minimal Video Score Reduction

| Field | Value |
| --- | --- |
| Company | Tiktok |
| Difficulty | MEDIUM |
| Topics | BINARY_SEARCH, GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/tiktok/coding-questions/686836890ed1b6fe83428ac6/practice?questionId=686839500ed1b6fe83428ac8 |

## Problem

In a social-media platform's video recommendation engine, each video has a relevance score in the integer array `scores` of length `n`, where a higher score means a better match to the user's interests. You want to "demote" every video so that none remain recommended, that is, drive all scores to 0 or below. You are allowed at most `k` operations; in each operation, you choose one video with a positive score and subtract a fixed integer `x` from it.

Return the **minimum** positive integer `x` such that, after at most `k` operations, all entries in `scores` are smaller than or equal to 0. If the array already contains no positive scores, return `1`, which is the smallest valid decrement. If the calculation is impossible, return `-1`.

**Constraints:**
- `$$1$$` ≤ `n` ≤ `$$10^5$$`
- `$$-10^9$$` ≤ `scores[i]` ≤ `$$10^9$$`
- `$$1$$` ≤ `k` ≤ `$$10^9$$`

**Example 1:**

> **Input:** scores = \[1, 2, 3], k = 4
> **Output:** 2
> **Explanation:** Choosing x = 2 lets you bring every score to zero or below using exactly 4 adjustments, which meets the limit.

**Example 2:**

> **Input:** scores = \[-1, 0, -5], k = 10
> **Output:** 1

**Example 3:**

> **Input:** scores = [150, -10, 200, 75, 0, 300], k = 12
> **Output:** 75

## 推荐算法

**二分每次扣分量，用向上取整统计所需次数**

每次扣 x 分时，正分 s 必须单独操作 ⌈s/x⌉ 次。把这些次数相加就是最低需求。增大 x 不会增加次数，因此可以二分找出第一个不超过预算 k 的扣分量。

共有 n 个分数，M 为最大正分，没有正分时取 0。时间 O(n + n log(M + 1))，额外空间 O(1)。

## 伪代码

```text
找最大正分 M，若不存在正分则返回 1
统计正分个数，若超过 k 则返回 -1
在闭区间 [1, M] 搜索，取中点 x 作为本次扣分量
    对每个正分 s，以长整数累计 ⌈s/x⌉，一旦超过 k 就停止计数
    若总次数不超过 k，记下 x 并继续搜索更小的值
    否则舍弃 x 及所有更小值
区间为空时返回记下的最小可行扣分量
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public int getMinAdjustments(int[] scores, int k) {
        int maxScore = getMaxScore(scores);

        if (maxScore <= 0) {
            return 1;
        }

        int positiveCount = 0;
        for (int score : scores) {
            if (score > 0)
                positiveCount++;
        }

        if (k < positiveCount) {
            return -1;
        }

        int left = 1, right = maxScore;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (canAdjustWithX(scores, k, mid)) {
                result = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return result;
    }

    private boolean canAdjustWithX(int[] scores, int k, int x) {
        long totalAdjustments = 0;

        for (int score : scores) {
            if (score > 0) {
                totalAdjustments += (score + x - 1) / x;
                if (totalAdjustments > k) {
                    return false;
                }
            }
        }

        return totalAdjustments <= k;
    }

    private int getMaxScore(int[] scores) {
        int max = 0;
        for (int score : scores) {
            max = Math.max(max, score);
        }
        return max;
    }
}
```

## Signature

```java
public int getMinAdjustments(int[] scores, int k)
```

## Test cases

**Case 1**

```
Input:    scores = [1, 2, 3]
Input:    k = 4
Expected: 2
```

**Case 2**

```
Input:    scores = [-1, 0, -5]
Input:    k = 10
Expected: 1
```

**Case 3**

```
Input:    scores = [150, -10, 200, 75, 0, 300]
Input:    k = 12
Expected: 75
```

**Case 4**

```
Input:    scores = [97, 101, 103, 107, 109, 113]
Input:    k = 15
Expected: 52
```

**Case 5**

```
Input:    scores = [50, 60, 70, 80, 90]
Input:    k = 3
Expected: -1
```
