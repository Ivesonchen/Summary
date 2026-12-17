# Check Prefix Permutation

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | GREEDY |
| Interview stage | OA |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69efd6ec96981f58ae1f6dce/practice?questionId=69efd6f096981f58ae1f6dcf |

## Problem

Given a permutation `p` of the integers from `1` to `n`, for each value `k` from `1` to `n`, determine whether there exists a contiguous subarray of `p` with exactly `k` elements that contains precisely the integers `1, 2, ..., k` in any order.

Return an integer array `result` of length `n`: For each `k` from `1` to `n`, the character at index `k - 1` is `1` if `k` is balanced and `0` otherwise.

**Constraints:**
- 1 ≤ `p.length` ≤ `$$10^5$$`
- 1 ≤ `p[i]` ≤ `n`
- All elements of `p` are **distinct**

**Example 1:**
> **Input:** p = [2, 4, 1, 3]
> **Output:** [1, 0, 0, 1]
> **Explanation:**
> - k=1: value 1 is at index 2, forming a length-1 subarray on its own → 1
> - k=2: values {1, 2} sit at indices 2 and 0, span of 3 ≠ 2 → 0
> - k=3: values {1, 2, 3} sit at indices 0, 2, and 3, span of 4 ≠ 3 → 0
> - k=4: all four values span exactly indices 0..3, span of 4 = 4 → 1

**Example 2:**
> **Input:** p = [5, 3, 1, 2, 4]
> **Output:** [1, 1, 1, 1, 1]

**Example 3:**
> **Input:** p = [1, 3, 2, 4]
> **Output:** [1, 0, 1, 1]

## 推荐算法

**按数值递增维护 1 到 k 所占的下标区间**

题目要的是一段连续位置，不要求这段从数组开头开始。由于每个数只出现一次，包含 1 到 k 的最短区间已有 k 个不同元素。当且仅当它的长度为 k，区间中没有其他数。

排列长度 n。时间 O(n)，位置表与整数答案数组占空间 O(n)。

## 伪代码

```text
扫描排列，记下每个数所在的下标
准备长度为 n 的整数数组，将最左和最右下标初始化为空区间
依次让 k 从 1 增长到 n
    用 k 的下标更新区间的左右端
    若右端减左端加一等于 k，就在结果的下标 k − 1 填 1，否则填 0
返回这个整数数组
```

## Solution

```java
import java.util.*;

class Solution {
    public int[] checkPrefixPermutation(int[] p) {
        int n = p.length;

        // pos[v] = index of value v in p
        int[] pos = new int[n + 1];
        for (int i = 0; i < n; i++) {
            pos[p[i]] = i;
        }

        int[] result = new int[n];
        int minPos = Integer.MAX_VALUE;
        int maxPos = Integer.MIN_VALUE;

        for (int k = 1; k <= n; k++) {
            minPos = Math.min(minPos, pos[k]);
            maxPos = Math.max(maxPos, pos[k]);
            // values {1..k} form a contiguous block iff their index span equals k
            result[k - 1] = (maxPos - minPos + 1 == k) ? 1 : 0;
        }

        return result;
    }
}
```

## Signature

```java
public int[] checkPrefixPermutation(int[] p)
```

## Test cases

**Case 1**

```
Input:    p = [2, 4, 1, 3]
Expected: [1, 0, 0, 1]
```

**Case 2**

```
Input:    p = [5, 3, 1, 2, 4]
Expected: [1, 1, 1, 1, 1]
```

**Case 3**

```
Input:    p = [1, 3, 2, 4]
Expected: [1, 0, 1, 1]
```

**Case 4**

```
Input:    p = [2, 1]
Expected: [1, 1]
```

**Case 5**

```
Input:    p = [1, 2, 3, 4]
Expected: [1, 1, 1, 1]
```

**Case 6**

```
Input:    p = [3, 4, 1, 2]
Expected: [1, 1, 0, 1]
```

**Case 7**

```
Input:    p = [1]
Expected: [1]
```

**Case 8**

```
Input:    p = [3, 1, 4, 2, 5]
Expected: [1, 0, 0, 1, 1]
```
