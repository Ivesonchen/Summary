# Longest Common Substring

| Field | Value |
| --- | --- |
| Category | DP1 |
| Group | 4 - Advanced |

## Problem

Find the longest common substring of two given strings.

**Assumptions**

- The two given strings are not null

**Examples**

```text
S = “abcde”, T = “cdf”, the longest common substring of S and T is “cd”
```

## 推荐算法

**记录恰好在两处结尾的公共后缀长度**

子串必须连续。任一前缀为空，或者两端字符不同，公共后缀长度就是 0。字符相同时，只能接在两个前缀各去掉一个字符后的公共后缀上。逐个扩展源串前缀，目标串从右向左更新，才能读到上一行的左上值。记录全表最大长度和它在源串中的结束位置，最后只截取一次。

两串长度为 m、n，答案长 L。时间 O((m+1)(n+1))，额外空间 O(n+1)，返回串占 O(L) 空间。

## 伪代码

```text
各列的公共后缀长度、最佳长度和结束位置都设为 0
源串前缀长度 i 从 1 增到 m：
    目标串前缀长度 j 从 n 降到 1：
        若末字符相同，后缀长[j] ← 后缀长[j−1] + 1
        若不相同，后缀长[j] ← 0
        若后缀长[j] 更长，记下这个长度和结束位置 i
返回源串从 结束位置−最佳长度 到结束位置之前的子串
```

## Solution

```java
class Solution {
	public String longestCommon(String source, String target) {
		int[] suffix = new int[target.length() + 1];
		int best = 0, end = 0;
		for (int i = 1; i <= source.length(); i++) {
			for (int j = target.length(); j >= 1; j--) {
				if (source.charAt(i - 1) == target.charAt(j - 1)) {
					suffix[j] = suffix[j - 1] + 1;
				} else {
					suffix[j] = 0;
				}
				if (suffix[j] > best) {
					best = suffix[j];
					end = i;
				}
			}
		}
		return source.substring(end - best, end);
	}
}
```

## 原有笔记与解法

### 原始笔记

二维数组 记录 字符串匹配长度

```text
    if(char at source != char at target) dp[i][j] = 0;
    else    dp[i][j] = dp[i - 1][j - 1] + 1
```

注意 start 和 longest 的操作方法

### 原始代码（仅供对照）

```java
public class Solution {
    public String longestCommon(String source, String target) {
      // Write your solution here
      int sLen = source.length();
      int tLen = target.length();
  
      int[][] dp = new int[sLen + 1][tLen + 1];
      int start = 0, longest = 0;
  
      for(int i = 1; i <= sLen; i++){
        for(int j = 1; j <= tLen; j++){
          if(source.charAt(i - 1) == target.charAt(j - 1)){
            dp[i][j] = dp[i - 1][j - 1] + 1;
            if(dp[i][j] > longest){
              longest = dp[i][j];
              start = i - longest;
            }
          } else {
            dp[i][j] = 0;
          }
        }
      }
  
      return source.substring(start, start + longest);
    }
  }
```
