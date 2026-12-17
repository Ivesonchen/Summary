# Longest Palindromic Substring

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 4 - Advanced |
| Source | <https://leetcode.com/problems/longest-palindromic-substring/> |

## Problem

Given a string S, find the longest palindromic substring in S.

**Assumptions**

- There exists one unique longest palindromic substring.
- The input S is not null.

**Examples**

```text
Input:   "abbc"
```

- Output:  "bb"

```text
Input:   "abcbcbd"
```

- Output:  "bcbcb" https://leetcode.com/problems/longest-palindromic-substring/

## 推荐算法

**从字符和字符间隙向两侧扩展**

奇数长回文的中心是一个字符，偶数长回文的中心在两个字符之间。单个字符和空串都是回文。只要两侧字符相同，就能在已有回文外再加一对。首次失配后，同一中心不可能再有更长的回文。枚举两类中心就不会漏解。

最坏时间 O(n²)，额外空间 O(1)，最后截取长度为 L 的返回串需要 O(L) 空间。

## 伪代码

```text
最佳起点和最长长度都设为 0
依次考察每个位置 i：
    分别从 (左, 右) = (i, i) 和 (i, i+1) 开始：
        当两端都在串内且字符相同：
            左端向左移一位，右端向右移一位
        此时回文在两端之间，长度为 右−左−1
        如果更长，记下起点 左+1 和这个长度
按最佳起点和最长长度截取并返回子串
```

## Solution

```java
class Solution {
	public String longestPalindrome(String s) {
		int start = 0, best = 0;
		for (int i = 0; i < s.length(); i++) {
			for (int gap = 0; gap <= 1; gap++) {
				int left = i, right = i + gap;
				while (left >= 0 && right < s.length()
						&& s.charAt(left) == s.charAt(right)) {
					left--;
					right++;
				}
				int length = right - left - 1;
				if (length > best) {
					start = left + 1;
					best = length;
				}
			}
		}
		return s.substring(start, start + best);
	}
}
```

## 原有笔记与解法

### 原始笔记

dp(i, j) represents whether s(i ... j) can form a palindromic substring,

```text
  dp(i, j) is true when s(i) equals to s(j) and s(i+1 ... j-1) is a palindromic substring.
  When we found a palindrome, check if it's the longest one. Time complexity O(n^2).
```

### 原始代码（仅供对照）

```java
public String longestPalindrome(String s) {
    int n = s.length();
    String res = null;
      
    boolean[][] dp = new boolean[n][n];
      
    for (int i = n - 1; i >= 0; i--) {
      for (int j = i; j < n; j++) {
        dp[i][j] = s.charAt(i) == s.charAt(j) && (j - i < 3 || dp[i + 1][j - 1]);
              
        if (dp[i][j] && (res == null || j - i + 1 > res.length())) {
          res = s.substring(i, j + 1);
        }
      }
    }
      
    return res;
  }
```
