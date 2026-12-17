# Find Balanced Prefix in Permutation

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, GREEDY |
| Interview stage | OA |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/69e9375efbaf3da6418286a4/practice?questionId=69e9376dfbaf3da6418286a5 |

## Problem

Given a permutation `p` of length `n`, a number `k` is **balanced** if there exist two indices `l` and `r` such that the subarray `[p[l], p[l+1], ..., p[r]]` is a permutation of the integers `1`, `2`, ..., `k`.

For each `k` from `1` to `n`, determine whether `k` is balanced. Return a **binary string** of length `n` where the `$$k^{\text{th}}$$` character is `'1'` if `k` is balanced and `'0'` otherwise. A permutation of length `n` contains each integer from `1` to `n` exactly once in any order.

**Constraints:**
- 1 ≤ `n` ≤ 2 × `$$10^5$$`
- 1 ≤ `p[i]` ≤ `n`
- All elements of `p` are **distinct**

**Example 1:**
> **Input:** p = [4, 1, 3, 2]
> **Output:** "1011"
> **Explanation:**
> - For k=1, the subarray [p[2]] = [1] is a permutation of {1}, so k=1 is balanced.
> - For k=2, no contiguous subarray is a permutation of {1, 2}, so k=2 is not balanced.
> - For k=3, the subarray [p[2], p[3], p[4]] = [1, 3, 2] is a permutation of {1, 2, 3}, so k=3 is balanced.
> - For k=4, the full array is a permutation of {1, 2, 3, 4}.
> - The balanced values are 1, 3, and 4, giving the answer "1011".

**Example 2:**
> **Input:** p = [1]
> **Output:** "1"

**Example 3:**
> **Input:** p = [2, 1]
> **Output:** "11"

## 推荐算法

**用逆排列追踪前 k 个数的最短覆盖段，逐位生成答案串**

数字 1 到 k 各出现一次。每加入一个新数字，只需更新出现位置的最小值和最大值。若两端之间正好有 k 个位置，里面必然全是这些数字。跨度较大时则有其他数字插在其中。

排列长度为 n。时间 O(n)，逆排列和二进制字符串共占空间 O(n)。

## 伪代码

```text
倒建位置表，让每个数都能直接找到它在排列里的位置
令左端为 n、右端为 -1，准备一个空字符串缓冲区
按数值 1、2、…、n 的顺序加入 k
    向两侧扩展覆盖段，直至包含 k 的位置
    若覆盖段长度恰为 k，就在串尾写字符 1，否则写字符 0
返回长度为 n 的字符串，第 k 个字符表示 k 是否平衡
```

## Solution

```java
import java.util.*;

class Solution {
    public String findBalancedNumbers(int[] p) {
        int n = p.length;
        int[] position = new int[n + 1];
        for (int i = 0; i < n; i++) {
            position[p[i]] = i;
        }

        StringBuilder answer = new StringBuilder();
        int minPos = n;
        int maxPos = -1;

        for (int k = 1; k <= n; k++) {
            int currentPos = position[k];
            minPos = Math.min(minPos, currentPos);
            maxPos = Math.max(maxPos, currentPos);

            if (maxPos - minPos + 1 == k) {
                answer.append('1');
            } else {
                answer.append('0');
            }
        }

        return answer.toString();
    }
}
```

## Signature

```java
public String findBalancedNumbers(int[] p)
```

## Test cases

**Case 1**

```
Input:    p = [4, 1, 3, 2]
Expected: "1011"
```

**Case 2**

```
Input:    p = [1]
Expected: "1"
```

**Case 3**

```
Input:    p = [2, 1]
Expected: "11"
```

**Case 4**

```
Input:    p = [5, 3, 1, 2, 4]
Expected: "11111"
```

**Case 5**

```
Input:    p = [2, 4, 1, 5, 3]
Expected: "10001"
```

**Case 6**

```
Input:    p = [2, 1, 4, 3]
Expected: "1101"
```

**Case 7**

```
Input:    p = [1, 2, 3, 4, 5]
Expected: "11111"
```

**Case 8**

```
Input:    p = [5, 4, 3, 2, 1]
Expected: "11111"
```
