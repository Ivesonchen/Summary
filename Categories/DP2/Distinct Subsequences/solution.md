# Distinct Subsequences

| Field | Value |
| --- | --- |
| Category | DP2 |

## Problem

Given two strings s and t, return the number of distinct subsequences of s
which equal t.

Example: s = "rabbbit", t = "rabbit" -> 3

## 推荐算法

**按是否选用当前下标计数，倒序更新目标前缀**

`count[j]` 表示从已读的 s 中选出下标，使字符依次组成 t 的前 j 位的方案数。空目标只需什么都不选，计数为 1。跳过当前字符保留原计数，若字符匹配，还能接在短一位的方案后。两类按是否使用当前下标区分。倒序更新保证同一下标不会选两次。

设两串长 m、n，时间 O((m+1)(n+1))，额外空间 O(n+1)。计数只会相加，超过 `int` 的中间值记为上限加一，不影响可表示的最终答案。

## 伪代码

```text
把 count[0] 设为 1，其余计数设为 0
按顺序读入 s 的每个字符 x：
    对目标前缀长度 j 从 n 倒数到 1：
        保留跳过 x 的计数 count[j]
        若 x 等于 t 的第 j 个字符：
            将 count[j−1] 加到 count[j]，最多记到 int 上限加一
把 count[n] 转为 int 后返回
```

## Solution

```java
class Solution {
	public int numDistinct(String s, String t) {
		int n = t.length();
		long limit = (long) Integer.MAX_VALUE + 1;
		long[] count = new long[n + 1];
		count[0] = 1;
		for (int i = 0; i < s.length(); i++) {
			for (int j = n; j >= 1; j--) {
				if (s.charAt(i) == t.charAt(j - 1)) {
					count[j] = Math.min(limit, count[j] + count[j - 1]);
				}
			}
		}
		return Math.toIntExact(count[n]);
	}
}
```

## 原有笔记与解法

### 原始笔记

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

### 原始代码（仅供对照）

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
