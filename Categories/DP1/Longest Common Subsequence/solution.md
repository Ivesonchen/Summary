# Longest Common Subsequence

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 4 - Advanced |

## Problem

Find the length of longest common subsequence of two given strings.

**Assumptions**

- The two given strings are not null

**Examples**

```text
S = “abcde”, T = “cbabdfe”, the longest common subsequence of s and t is {‘a’, ‘b’, ‘d’, ‘e’}, the length is 4.
```

## 推荐算法

**比较两个前缀，允许跳过不匹配的字符**

每格保存两个前缀的最长公共子序列长度。任一前缀为空时长度为 0。末字符相同时，可以让最优解用这对末字符，接在两个较短前缀的公共子序列之后。若不相同，至少一个末字符不能用，分别跳过一个并取较大值。自左向右更新时要另存左上值，避免重复使用同一字符。

源串长 m，目标串长 n。时间 O((m+1)(n+1))，额外空间 O(n+1)。

## 伪代码

```text
为目标串的每个前缀准备一个长度，初值都为 0
依次读取源串字符 x：
    左上值 ← 0
    依次考察目标串长度 j 从 1 到 n 的前缀：
        暂存本列旧长度，表示跳过 x 的结果
        若 x 等于目标前缀末字符，本列长度 ← 左上值 + 1
        否则本列长度 ← 较大值(本列旧长度, 左列新长度)
        把暂存的旧长度交给下一列作左上值
返回两个前缀都取完整字符串时的长度
```

## Solution

```java
class Solution {
	public int longest(String source, String target) {
		int n = target.length();
		int[] length = new int[n + 1];
		for (int i = 0; i < source.length(); i++) {
			int diagonal = 0;
			for (int j = 1; j <= n; j++) {
				int above = length[j];
				if (source.charAt(i) == target.charAt(j - 1)) {
					length[j] = diagonal + 1;
				} else {
					length[j] = Math.max(above, length[j - 1]);
				}
				diagonal = above;
			}
		}
		return length[n];
	}
}
```

## 原有笔记与解法

### 原始笔记

利用 order 来判定 是否

### 原始代码（仅供对照）

```java
public class Solution {
    public int longest(String source, String target) {
      // Write your solution here
      int sLen = source.length();
      int tLen = target.length();
  
      int[][] dp = new int[sLen + 1][tLen + 1];
      int order = 0;
      int res = 0;
      for(int i = 1; i <= sLen; i++){
        for(int j = 1; j <= tLen; j++){
          if(source.charAt(i - 1) == target.charAt(j - 1)){
            if(j > order){
              order = j;
              res++;
              break;
            }
          }
        }
      }
      return res;
    }
}

/**
 * Solution: match[i][j]: s前i个字母和t前j个字母的longest common subsequence (maybe not including i and j)

s.charAt(i - 1) == t.charAt(j - 1)时，match[i][j] = match[i - 1][j - 1] + 1，否则match[i][j] = Math.max(match[i - 1][j], match[i][j - 1]);
 */
public int longest(String s, String t) {
    int[][] match = new int[s.length() + 1][t.length() + 1];
    for (int i = 1; i <= s.length(); i++) {
      for (int j = 1; j <= t.length(); j++) {
        if (s.charAt(i - 1) == t.charAt(j - 1)) {
          match[i][j] = match[i - 1][j - 1] + 1;
        } else {
          match[i][j] = Math.max(match[i - 1][j], match[i][j - 1]);
        }
      }
    }
    return match[s.length()][t.length()];
  }
```
