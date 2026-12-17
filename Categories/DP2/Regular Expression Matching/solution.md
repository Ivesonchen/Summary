# Regular Expression Matching

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 3 - Hard |

## Problem

Implement regular expression matching with support for '.' and '*'. '.' Matches any single character. '*' Matches zero or more of the preceding element. The matching should cover the entire input string (not partial).

**Example**

- isMatch("aa","a") → false

- isMatch("aa","aa") → true

- isMatch("aaa","aa") → false

- isMatch("aa", "a*") → true

- isMatch("aa", ".*") → true

- isMatch("ab", ".*") → true

- isMatch("aab", "c*a*b") → true

## 推荐算法

**用前缀匹配表区分星号重复零次和再重复一次**

`D(i,j)` 表示长度分别为 i、j 的输入前缀和模式前缀能否完全匹配。两个空前缀匹配。普通字符或 `.` 要消耗一个输入字符。遇到 `x*`，可跳过这两项，也可在 x 匹配时再消耗一个输入字符，并保留 `x*` 继续匹配。先算空输入这一行，再按行向右填，左边和上一行的结果都可直接使用。

输入长 m，模式长 n。时间和额外空间均为 O((m+1)(n+1))。

## 伪代码

```text
若模式以星号开头或有连续星号，返回假
匹配表初始全假，仅 D(0,0) 为真
按输入前缀长度 i 从 0 到 m 逐行处理：
    按模式前缀长度 j 从 1 到 n 向右处理：
        若模式末尾是 x*：
            先令 D(i,j) ← D(i,j−2)，表示跳过 x*
            若 i > 0 且（x 是点号或等于输入末字符），再允许从 D(i−1,j) 转移
        否则若 i > 0 且模式末字符能匹配输入末字符：
            D(i,j) ← D(i−1,j−1)
返回 D(m,n)
```

## Solution

```java
class Solution {
	public boolean isMatch(String input, String pattern) {
		if (pattern.startsWith("*") || pattern.contains("**")) return false;
		int m = input.length(), n = pattern.length();
		boolean[][] ok = new boolean[m + 1][n + 1];
		ok[0][0] = true;
		for (int i = 0; i <= m; i++) {
			for (int j = 1; j <= n; j++) {
				char p = pattern.charAt(j - 1);
				if (p == '*') {
					char x = pattern.charAt(j - 2);
					ok[i][j] = ok[i][j - 2];
					if (i > 0 && (x == '.' || x == input.charAt(i - 1))) {
						ok[i][j] |= ok[i - 1][j];
					}
				} else if (i > 0 && (p == '.' || p == input.charAt(i - 1))) {
					ok[i][j] = ok[i - 1][j - 1];
				}
			}
		}
		return ok[m][n];
	}
}
```

## 原有笔记与解法

### 原始笔记

```text
如果 p.charAt(j) == s.charAt(i) : dp[i][j] = dp[i-1][j-1]；
    如果 p.charAt(j) == '.' : dp[i][j] = dp[i-1][j-1]；
    如果 p.charAt(j) == '*'：
    如果 p.charAt(j-1) != s.charAt(i) : dp[i][j] = dp[i][j-2] //in this case, a* only counts as empty
    如果 p.charAt(i-1) == s.charAt(i) or p.charAt(i-1) == '.'：
    dp[i][j] = dp[i-1][j] //in this case, a* counts as multiple a
    or dp[i][j] = dp[i][j-1] // in this case, a* counts as single a
    or dp[i][j] = dp[i][j-2] // in this case, a* counts as empty
```

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean isMatch(String input, String pattern) {
      // Write your solution here
  
      int m = input.length();
      int n = pattern.length();
  
      boolean[][] dp = new boolean[m + 1][n + 1];
      dp[0][0] = true;
  
      for(int i = 2; i <= n; i++){
        if(pattern.charAt(i - 1) == '*'){
          dp[0][i] = dp[0][i - 2];
        }
      }
      // 如果出现这种情况 下一个位置不管是什么都可以匹配
  
      for(int i = 0; i < m; i++){
        for(int j = 0; j < n; j++){
          if(pattern.charAt(j) == '.'){
            dp[i + 1][j + 1] = dp[i][j];
          }
          if(pattern.charAt(j) == input.charAt(i)){
            dp[i+1][j+1] = dp[i][j];
          }
  
          if(pattern.charAt(j) == '*'){
            if(pattern.charAt(j - 1) != input.charAt(i) && pattern.charAt(j - 1) != '.'){
              dp[i + 1][j + 1] = dp[i + 1][j - 1];      // a* only counts as empty
            } else {
              dp[i + 1][j + 1] = dp[i + 1][j] || dp[i][j + 1] || dp[i + 1][j - 1];
              // a* counts as multiple a    or     a* counts as single a      or     a* counts as empty
            }
          }
        }
      }
      return dp[m][n];
    }
  }
```
