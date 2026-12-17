# Longest Common Subsequence-Substring

| Field | Value |
| --- | --- |
| Company | Microsoft |
| Difficulty | MEDIUM |
| Topics | STRING, DYNAMIC_PROGRAMMING |
| Interview stage | OA, ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/microsoft/coding-questions/6a0236a62608e589a944a2b9/practice?questionId=6a0237332608e589a944a2be |

## Problem

*(This question is a variation of the LeetCode question [1143. Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given two strings `x` and `y`, return the length of the **longest subsequence** of `x` that is also a **substring** of `y`. If no non-empty match exists, return `0`.

A subsequence is formed by deleting zero or more characters from a string without changing the order of the remaining characters. A substring is a contiguous segment of one or more characters within a string.

**Constraints:**
- 1 ≤ `x.length()`, `y.length()` ≤ 1000

**Example 1:**
> **Input:** x = "abcd", y = "abdc"
> **Output:** 3
> **Explanation:** The longest string that is both a subsequence of "abcd" and a substring of "abdc" is "abd" (length 3). It is a subsequence of "abcd" using positions 0, 1, and 3, and a substring of "abdc" at positions 0 to 2.

**Example 2:**
> **Input:** x = "abcde", y = "zzbcdzz"
> **Output:** 3

**Example 3:**
> **Input:** x = "axbxcxd", y = "abcd"
> **Output:** 4

## 推荐算法

**固定 y 中的结束位置，按 x 的前缀做动态规划**

表中第 i 行第 j 列表示在 x 的前 i 个字符中能按序选出、且恰好在 y 第 j 个字符处结束的最长连续片段长度。x 可以跳过字符，y 的片段却不能断开，因此不匹配时只从上一行继承。

设 x 长 n、y 长 m。每个前缀组合只处理一次，时间 O(nm)，二维表空间 O(nm)。

## 伪代码

```text
建全零表，空前缀对应的行和列保持为零，答案置零
按顺序逐个增加 x 的前缀长度 i
    枚举 y 的结束位置 j，从 1 起计数
        若两个当前位置字符相同，用左上格的长度加一，向后接上这个字符
        若不同，就跳过 x 的当前字符，照抄正上方同一列的长度
        用当前长度更新全局最大值
返回全表最大值，没有共同字符时为零
```

## Solution

```java
class Solution {
    public int longestSubsequence(String x, String y) {
        int n = x.length();
        int m = y.length();

        // dp[i][j] = longest subsequence of x[0..i-1] that is a substring of y ending at j-1
        int[][] dp = new int[n + 1][m + 1];
        int best = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (x.charAt(i - 1) == y.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = dp[i - 1][j];
                }

                if (dp[i][j] > best) {
                    best = dp[i][j];
                }
            }
        }

        return best;
    }
}
```

## Signature

```java
public int longestSubsequence(String x, String y)
```

## Test cases

**Case 1**

```
Input:    x = "abcd"
Input:    y = "abdc"
Expected: 3
```

**Case 2**

```
Input:    x = "abcde"
Input:    y = "zzbcdzz"
Expected: 3
```

**Case 3**

```
Input:    x = "axbxcxd"
Input:    y = "abcd"
Expected: 4
```

**Case 4**

```
Input:    x = "abc"
Input:    y = "xyz"
Expected: 0
```

**Case 5**

```
Input:    x = "abc"
Input:    y = "azbzc"
Expected: 1
```

**Case 6**

```
Input:    x = "aaaa"
Input:    y = "aa"
Expected: 2
```

**Case 7**

```
Input:    x = "ababa"
Input:    y = "baba"
Expected: 4
```

**Case 8**

```
Input:    x = "dcba"
Input:    y = "abcd"
Expected: 1
```
