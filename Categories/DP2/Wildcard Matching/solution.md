# Wildcard Matching

| Field | Value |
| --- | --- |
| Category | DP2 |
| Group | 3 - Hard |

## Problem

Given two strings where first string is a normal string and second string may contain wild card characters. Write a function that returns true if the two strings match. The following are allowed wildcard characters in first string.

```text
--> Matches with 0 or more instances of any character or set of characters.
? --> Matches with any one character.
```

**Assumptions**

- The two strings are both not null.
- Assume there is no more than one '*' adjacent to each other.

**Examples**

```text
input = "abc", pattern = "?*", return true.
```

## 推荐算法

**逐行匹配前缀，把星号当作独立通配符**

按示例，第二个参数 `pattern` 才是模式。每格表示两个前缀能否完全匹配。空输入只能匹配空模式或全是 `*` 的模式。这里的 `*` 不依赖前一个字符，它可以匹配空串，取本行左格，也可以多匹配一个字符，取上一行同列。`?` 只匹配一个字符。每行从左向右算，只保留相邻两行。

输入和模式长度分别为 m、n。时间 O((m+1)(n+1))，额外空间 O(n+1)。

## 伪代码

```text
令上一行的第 0 列为真，其余列只有在模式前缀全是星号时才为真
依次取输入字符 x：
    新建全假的本行，空模式不能匹配非空输入
    从左向右扫描模式的第 j 个字符：
        若为星号，本行[j] ← 本行[j−1] 或 上行[j]
        若为问号或等于 x，本行[j] ← 上行[j−1]
        其余情况保持为假
    把本行作为下一轮的上一行
返回最后一行的末列
```

## Solution

```java
class Solution {
	public boolean match(String input, String pattern) {
		int n = pattern.length();
		boolean[] previous = new boolean[n + 1];
		previous[0] = true;
		for (int j = 1; j <= n; j++) {
			previous[j] = previous[j - 1] && pattern.charAt(j - 1) == '*';
		}
		for (int i = 0; i < input.length(); i++) {
			boolean[] current = new boolean[n + 1];
			for (int j = 1; j <= n; j++) {
				char p = pattern.charAt(j - 1);
				if (p == '*') {
					current[j] = current[j - 1] || previous[j];
				} else if (p == '?' || p == input.charAt(i)) {
					current[j] = previous[j - 1];
				}
			}
			previous = current;
		}
		return previous[n];
	}
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean match(String input, String pattern) {
      // Write your solution here
      int m = input.length();
      int n = pattern.length();
  
      boolean[][] dp = new boolean[m + 1][n + 1];
      dp[0][0] = true;
  
      for(int i = 1; i <= n; i++){
        if(pattern.charAt(i - 1) == '*'){
          dp[0][i] = true;
        } else {
          break;
        }
      }
  
      for(int i = 1; i <= m; i++){
        for(int j = 1; j <= n; j++){
          //字符相等或者 等于 ?    斜角传递
          //字符等于*    上左传递
          if(pattern.charAt(j - 1) == '*'){
            dp[i][j] = dp[i - 1][j] || dp[i][j - 1];
          } else if(input.charAt(i - 1) == pattern.charAt(j - 1) || pattern.charAt(j - 1) == '?'){
            dp[i][j] = dp[i - 1][j - 1];
          }
        }
      }
  
      return dp[m][n];
    }
  }
```
