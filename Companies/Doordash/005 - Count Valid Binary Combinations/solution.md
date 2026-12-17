# Count Valid Binary Combinations

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING, MEMOIZATION |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/6784482e0e1dbb6a0938577e/practice?questionId=67844afb0e1dbb6a0938577f |

## Problem

Given an integer array and a pattern string containing characters `'0'`, `'1'`, and `'?'`, determine the number of valid string combinations that can be formed by replacing each `'?'` in the pattern with either `'0'` or `'1'`.

The array `arr` specifies the exact lengths of consecutive `'1'` segments that must appear in the string. For example:

- A value of `1` in array corresponds to one consecutive `'1'`, which can be part of strings like `"100"`, `"010"`, or `"001"`.
- The sequence of `'1'`s in the string must match the order and lengths specified in the array. For example:
  - `"1101"` matches array `[2, 1]`.
  - `"1101"` does **not** match array `[1, 2]`.

Return the total count of valid combinations where the pattern matches the sequence of consecutive `'1'`s defined by an array.

**Constraints:**
- 1 <= arr.length <= 100
- 1 <= arr[i] <= pattern.length
- 1 <= pattern.length <= 1000
- Pattern consists only of characters `'0'`, `'1'`, and `'?'`.

**Example 1:**
> **Input:** pattern = "?0??10", arr = [1,2]
> **Output:** 1
> **Explanation:** There is only one valid string that matches the pattern and satisfies the array constraints which is "100110".

**Example 2:**
> **Input:** pattern = "?00??", arr = [1,1]
> **Output:** 2
> **Explanation:** Valid strings are "10010" and "10001".

**Example 3:**
> **Input:** pattern = "10?11??0", arr = [1,3,2]
> **Output:** 0

## 推荐算法

**按已放好的连续段数和前缀长度计数，用零的前缀和检查整段**

固定所需的连续 1 段数，合法前缀的最后一位要么是 0，要么恰好结束最后一段 1。后一种情况必须保证整段没有固定的 0，段前还有位置时必须能填 0 作分隔。两类互不重复，所以可以相加。

设串长 n、段数 m、中间计数最多 b 位。状态转移 O(nm) 次，滚动数组保存 O(n) 个数。计入大整数运算，时间上界 O(nmb)，计数空间 O(nb) 位，另有 O(n) 个前缀计数。countExact 返回精确值，原 int 接口越界会报错。

## 伪代码

```text
预先统计每个前缀中固定 0 的个数
没有段时，空前缀有一种填法，其他前缀仅当没有固定 1 时有一种填法
按给定顺序加入每一段，设本段长度为 d，新的一行先全部置零
    依次考虑长度 i 从 1 到 n 的前缀
        若末位能填 0，加入本行长度 i − 1 的方案数
        令 s = i − d，若 s 非负且前缀 i 与前缀 s 的固定 0 数相同
            若 s 为零或下标 s − 1 能填 0，加入上一行长度 max(0, s − 1) 的方案数
    把本行作为下一轮的上一行
返回所有段都放好时长度 n 的方案数
```

## Solution

```java
import java.math.BigInteger;
import java.util.Arrays;

class Solution {
    public int countValidCombinations(String pattern, int[] arr) {
        return countExact(pattern, arr).intValueExact();
    }

    public BigInteger countExact(String pattern, int[] arr) {
        int n = pattern.length();
        int[] zeros = new int[n + 1];
        BigInteger[] prev = new BigInteger[n + 1];
        prev[0] = BigInteger.ONE;
        for (int i = 1; i <= n; i++) {
            char ch = pattern.charAt(i - 1);
            zeros[i] = zeros[i - 1] + (ch == '0' ? 1 : 0);
            prev[i] = ch == '1' ? BigInteger.ZERO : prev[i - 1];
        }
        for (int length : arr) {
            BigInteger[] next = new BigInteger[n + 1];
            Arrays.fill(next, BigInteger.ZERO);
            for (int i = 1; i <= n; i++) {
                if (pattern.charAt(i - 1) != '1') next[i] = next[i - 1];
                int start = i - length;
                if (start < 0 || zeros[i] != zeros[start]) continue;
                if (start > 0 && pattern.charAt(start - 1) == '1') continue;
                int before = Math.max(0, start - 1);
                next[i] = next[i].add(prev[before]);
            }
            prev = next;
        }
        return prev[n];
    }
}
```

## Signature

```java
public int countValidCombinations(String pattern, int[] arr)
```

## Test cases

**Case 1**

```
Input:    pattern = "?0??10"
Input:    arr = [1, 2]
Expected: 1
```

**Case 2**

```
Input:    pattern = "?00??"
Input:    arr = [1, 1]
Expected: 2
```

**Case 3**

```
Input:    pattern = "10?11??0"
Input:    arr = [1, 3, 2]
Expected: 0
```

**Case 4**

```
Input:    pattern = "??????1"
Input:    arr = [2, 1]
Expected: 4
```

**Case 5**

```
Input:    pattern = "??00?1?1??"
Input:    arr = [1, 2, 1, 1]
Expected: 2
```

**Case 6**

```
Input:    pattern = "10?0"
Input:    arr = [1, 2, 1, 1]
Expected: 0
```
