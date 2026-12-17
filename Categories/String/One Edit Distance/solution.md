# One Edit Distance

| Field | Value |
| --- | --- |
| Category | String |
| Group | 2 - Medium |
| Source | <https://leetcode.com/problems/one-edit-distance/solution/> |

## Problem

Determine if two given Strings are one edit distance.

One edit distance means you can only insert one character/delete one character/replace one character to another character in one of the two given Strings and they will become identical.

**Assumptions**

- The two given Strings are not null

**Examples**

```text
s = "abc", t = "ab" are one edit distance since you can remove the trailing 'c' from s so that s and t are identical

s = "abc", t = "bcd" are not one edit distance
```

- https://leetcode.com/problems/one-edit-distance/solution/

## 推荐算法

**第一次不同决定编辑方式，之后必须逐字符相同**

等长时只能替换，所以两边都跳过一个字符。相差一位时只能在较长串中跳过一个字符，这等价于给短串插入或从长串删除。题目要求恰好一次编辑，两个相同的串应返回假。若较短串全都匹配，长度差一才算一次尾部编辑。

两串长为 n、m，按码点比较。时间 O(n + m)，额外空间 O(1)，不复制剩余子串。

## 伪代码

```text
计算两个串的码点数，若长度差大于一，返回假
两个指针从串首开始，标记为尚未编辑
当两串都没读完时：
    若当前码点相同，两边各前进一步，继续
    若已经编辑过，返回假
    标记为已编辑
    若等长，两边各跳过一个码点，否则只在较长串跳过一个码点
若已经编辑过，返回真，否则返回两串长度是否相差一
```

## Solution

```java
class Solution {
    public boolean oneEditDistance(String source, String target) {
        int m = source.codePointCount(0, source.length());
        int n = target.codePointCount(0, target.length());
        if (Math.abs(m - n) > 1) return false;
        int i = 0, j = 0;
        boolean edited = false;
        while (i < source.length() && j < target.length()) {
            int a = source.codePointAt(i), b = target.codePointAt(j);
            if (a == b) {
                i += Character.charCount(a);
                j += Character.charCount(b);
                continue;
            }
            if (edited) return false;
            edited = true;
            if (m >= n) i += Character.charCount(a);
            if (n >= m) j += Character.charCount(b);
        }
        return edited || m != n;
    }
}
```

## 原有笔记与解法

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean oneEditDistance(String source, String target) {
      // Write your solution here
      int lenM = source.length();
      int lenN = target.length();
  
      int[][] dp = new int[lenM + 1][lenN + 1];
  
      for(int i = 1 ; i < lenM + 1; i++){
        dp[i][0] = i;
      }
  
      for(int i = 1; i < lenN + 1; i++){
        dp[0][i] = i;
      }
  
      for(int i = 1; i < lenM + 1; i++){
        for(int j = 1; j < lenN + 1; j++){
          
          if(source.charAt(i - 1) == target.charAt(j - 1)){
            dp[i][j] = dp[i - 1][j - 1];
          } else {
            int mn = Math.min(dp[i-1][j], dp[i][j-1]);
  
            dp[i][j] = Math.min(mn, dp[i-1][j-1]) + 1;
          }
        }
      }
      return dp[lenM][lenN] == 1;
    }
}

class Solution {
  public boolean isOneEditDistance(String s, String t) {
    int ns = s.length();
    int nt = t.length();

    // Ensure that s is shorter than t.
    if (ns > nt)
      return isOneEditDistance(t, s);

    // The strings are NOT one edit away distance  
    // if the length diff is more than 1.
    if (nt - ns > 1)
      return false;

    for (int i = 0; i < ns; i++)
      if (s.charAt(i) != t.charAt(i))
        // if strings have the same length
        if (ns == nt)
          return s.substring(i + 1).equals(t.substring(i + 1));
        // if strings have different lengths
        else
          return s.substring(i).equals(t.substring(i + 1));

    // If there is no diffs on ns distance
    // the strings are one edit away only if
    // t has one more character. 
    return (ns + 1 == nt);
  }
}
```
