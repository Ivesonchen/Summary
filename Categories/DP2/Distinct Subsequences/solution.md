# Distinct Subsequences

| Field | Value |
| --- | --- |
| Category | DP2 |

## Problem

Given two strings s and t, return the number of distinct subsequences of s
which equal t.

Example: s = "rabbbit", t = "rabbit" -> 3

思路：双序列 DP。
状态：counts[i][j] = s 的前 i 个字符里，有多少个子序列等于 t 的前 j 个字符。
转移：
  - 无论如何都可以"不使用 s[i-1]"        -> counts[i-1][j]
  - 若 s[i-1] == t[j-1]，还可以"用上它"   -> 再加 counts[i-1][j-1]
边界：counts[i][0] = 1（空串是任何串的一个子序列，且只有一种取法）。
每一行只依赖上一行，可以压成一维；注意此时内层必须从右往左遍历，
否则 counts[j-1] 会先被本轮更新覆盖掉。

Time  O(m * n)
Space O(n)

## Solution

```java
public class Solution {
    public int numDistinct(String s, String t) {
        int targetLength = t.length();
        long[] counts = new long[targetLength + 1];
        counts[0] = 1;

        for (int i = 1; i <= s.length(); i++) {
            char sourceChar = s.charAt(i - 1);
            for (int j = targetLength; j >= 1; j--) {
                if (sourceChar == t.charAt(j - 1)) {
                    counts[j] += counts[j - 1];
                }
            }
        }

        return (int) counts[targetLength];
    }
}
```
