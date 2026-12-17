# Interleave Strings

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 4 - Advanced |

## Problem

Given three strings A, B and C. Determine if C can be created by merging A and B in a way that maintains the relative order of the characters in A and B.

**Assumptions**

- none of A, B, C is null

**Examples**

```text
C = "abcde", A = "acd", B = "be", return true
C = "abcde", A = "adc", B = "be", return false
```

## 推荐算法

**按已用的两个前缀判断能否交错组成目标**

用了 a 的前 i 位和 b 的前 j 位，就必须恰好组成 c 的前 `i+j` 位。两个空前缀可以组成空串。最后一位要么取自 a，要么取自 b，既要字符吻合，也要取它之前的前缀可行。逐行从左向右更新，旧的本列代表少用一位 a，新的左列代表少用一位 b。两种来源都要考虑。

设 a、b 长度为 m、n，时间 O((m+1)(n+1))，额外空间 O(n+1)。

## 伪代码

```text
若 a 和 b 的长度之和不等于 c 的长度，返回假
初始只有两个空前缀的组合可行
按 i 从 0 到 m、每行 j 从 0 到 n 遍历，跳过 (0, 0)：
    要匹配的字符 ← c[i+j−1]
    来自 a ← i > 0 且本列旧值为真且 a[i−1] 正好匹配
    来自 b ← j > 0 且左列新值为真且 b[j−1] 正好匹配
    本列可行性 ← 来自 a 或来自 b
返回用完两个串时的可行性
```

## Solution

```java
class Solution {
	public boolean canMerge(String a, String b, String c) {
		int m = a.length(), n = b.length();
		if ((long) m + n != c.length()) return false;
		boolean[] ok = new boolean[n + 1];
		ok[0] = true;
		for (int i = 0; i <= m; i++) {
			for (int j = 0; j <= n; j++) {
				if (i == 0 && j == 0) continue;
				char need = c.charAt(i + j - 1);
				boolean fromA = i > 0 && ok[j] && a.charAt(i - 1) == need;
				boolean fromB = j > 0 && ok[j - 1] && b.charAt(j - 1) == need;
				ok[j] = fromA || fromB;
			}
		}
		return ok[n];
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean canMerge(String a, String b, String c) {
      // Write your solution here
      int aLen = a.length();
      int bLen = b.length();
  
      if(aLen + bLen != c.length()) return false;
  
      boolean[][] dp = new boolean[aLen + 1][bLen + 1];
  
      // int cIdx = 0;
      // dp[0][0] = true;
  
      for(int i = 0; i <= aLen; i++){
        for(int j = 0; j <= bLen; j++){
          if(i == 0 && j == 0) dp[i][j] = true;
  
          if(i > 0 && a.charAt(i - 1) == c.charAt(i + j - 1)) {
            dp[i][j] = dp[i][j] || dp[i - 1][j];
          }
          if(j > 0 && b.charAt(j - 1) == c.charAt(i + j - 1)) {
            dp[i][j] = dp[i][j] || dp[i][j - 1];
          }
        }
      }
  
      return dp[aLen][bLen];
    }
  }
```
