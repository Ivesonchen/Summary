# Regex Pattern Matching

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | HARD |
| Topics | DYNAMIC_PROGRAMMING, BACKTRACKING |
| Interview stage | OA |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67a23a54c5f86173882e3d8c/practice?questionId=67a23c6bc5f86173882e3d8d |

## Problem

Developers are building a simplified regex matching engine for their NLP use cases. The regex format follows these rules:

- It consists of lowercase English letters, `"("`, `")"`, `"."`, and `"*"`.
- `"."` matches exactly one lowercase English letter.
- A character followed by `"*"` matches zero or more occurrences of that character.
- If an expression is enclosed in parentheses `"(...)"`, it is treated as a single unit. Any `"*"` after such an expression applies to the entire group.
- Parenthesized expressions never contain `"*"` inside, and there are no nested parentheses.

Given an array `arr` containing lowercase English words only and a regex pattern `regex`, determine if each word matches the pattern. Return an array of `"YES"` or `"NO"` for each word.

**Example Regex Behavior:**
- "(ab)*d" matches "d", "ababd", "abd", but not "abbd" or "abab".
- "ab*d" matches "abbbd", "ad", "abd", but not "ababd".
- "a(b.d)*" matches "abcdbcd", "abcdbed", "abed", "a", but not "bcd" or "abd".
- "(.)*" matches "a", "aa", "aaa", "b", "bb", but not "ac", "and", or "bcd".

**Constraints:**
- 1 <= `arr[i].length` <= 100
- `regex` is a valid pattern under the given rules

**Example 1:**

> **Input:** regex = "ab(e.r)*e", arr = ["abbeere", "abefretre"]
> **Output:** ["NO", "YES"]
> **Explanation:**
> - arr[0] = "abbeere" doesn't match the regex "ab(e.r)*e".
> - arr[1] = "abefretre" matches the regex "ab(e.r)\*e", if we replace '*' with 2 occurrences of "e.r", i.e. it becomes "abe.re.re". Now, replace both '.' with 'f' and 't' respectively.
> Hence, the answer is ["NO", "YES"].

**Example 2:**

> **Input:** regex = "..()\*e\*", arr = ["code", "abeee", "cd"]
> **Output:** ["NO", "YES", "YES"]
> **Explanation:**
>- arr[0] = "code" doesn't matches the regex "..()\*e\*".
>- arr[1] = "abeeee" matches the regex "..()\*e\*", if we replace first '\*' with 0 occurrences of "" (an empty string) and second '\*' with 3 occurrences of "e", i.e. it becomes "..eee". Now, replace both '.' with 'a' and 'b' respectively.
>- arr[2] = "cd" matches the regex "..()\*e\*", if we replace first '\*' with 0 occurrences of "" and second '*' with 0 occurrences of "e", i.e. it becomes "..". Now, replace both '.' with 'c' and 'd' respectively.
>Hence, the answer is ["NO", "YES", "YES"].

**Example 3:**

> **Input:** regex = "a.\*b\*", arr = ["a","ab","aaabbb","abbba","b"]
> **Output:** ["YES","YES","YES","YES","NO"]

## 推荐算法

**按模式单元推进可匹配的前缀长度**

把一个字符或一对括号内的内容当成一个单元。普通单元必须匹配一次，带星号的单元既能跳过，也能从刚到达的位置再匹配一次。按点号的定义和例 1，每次出现都独立匹配任意一个字母，所以 `(.)*` 也接受 `ac`，与题面的一条说明不同。

模式长 m，单词数 q，各词长为 nᵢ，最长为 L。各单元宽度之和不超过 m，总时间 O((m + 1) Σ(nᵢ + 1))，辅助空间 O(L + 1)，结果占 O(q)。

## 伪代码

```text
对每个单词，把能匹配的前缀长度初始化为集合 {0}
    从左到右读取一个字符或整个括号组，再看它后面有没有星号
        空组不消耗字母，直接跳过这个单元及其星号
        有星号就沿用原集合，否则为下一轮新建空集合
        从短到长检查每个可达长度 p，带星号时也检查本轮新到达的位置
            若从 p 起能逐字匹配整个单元，点号可配任一字母
                把 p 加上单元宽度后的长度记入下一轮集合
        用下一轮集合继续处理后面的单元
    最后若能到达词尾就记录 YES，否则记录 NO
按单词原顺序返回全部判断
```

## Solution

```java
class Solution {
    public String[] regexPatternMatching(String regex, String[] arr) {
        String[] answer = new String[arr.length];
        for (int i = 0; i < arr.length; i++) {
            answer[i] = dfs(0, 0, regex, arr[i]) ? "YES" : "NO";
        }
        return answer;
    }

    public boolean dfs(int i, int j, String regex, String str) {
        boolean[] reachable = new boolean[str.length() + 1];
        reachable[i] = true;
        while (j < regex.length()) {
            boolean group = regex.charAt(j) == '(';
            int width = group ? getWidth(regex, j + 1) : 1;
            int end = group ? j + width + 2 : j + 1;
            boolean repeat = end < regex.length() && regex.charAt(end) == '*';
            if (width > 0) {
                boolean[] next = repeat ? reachable : new boolean[reachable.length];
                int start = group ? j + 1 : j;
                for (int p = i; p + width <= str.length(); p++) {
                    if (reachable[p] && matches(str, p, regex, start, width)) {
                        next[p + width] = true;
                    }
                }
                reachable = next;
            }
            j = repeat ? end + 1 : end;
        }
        return reachable[str.length()];
    }

    private boolean matches(String text, int i, String regex, int start, int width) {
        if (i + width > text.length()) return false;
        for (int k = 0; k < width; k++) {
            char c = regex.charAt(start + k);
            if (c != '.' && c != text.charAt(i + k)) return false;
        }
        return true;
    }

    public boolean matchParanthesis(int i, int j, int width, String regex, String str) {
        return matches(str, i, regex, j + 1, width);
    }

    public int getWidth(String regex, int start) {
        return regex.indexOf(')', start) - start;
    }
}
```

## Signature

```java
public String[] regexPatternMatching(String regex, String[] arr)
```

## Test cases

**Case 1**

```
Input:    regex = "ab(e.r)*e"
Input:    arr = ["abbeere", "abefretre"]
Expected: ["NO", "YES"]
```

**Case 2**

```
Input:    regex = "..()*e*"
Input:    arr = ["code", "abeee", "cd"]
Expected: ["NO", "YES", "YES"]
```

**Case 3**

```
Input:    regex = "a.*b*"
Input:    arr = ["a", "ab", "aaabbb", "abbba", "b"]
Expected: ["YES", "YES", "YES", "YES", "NO"]
```

**Case 4**

```
Input:    regex = "abc*d*"
Input:    arr = ["ab", "abcd", "abcccd", "abdd", "abcdddd"]
Expected: ["YES", "YES", "YES", "YES", "YES"]
```

**Case 5**

```
Input:    regex = "a(b.c)*d*"
Input:    arr = ["ad", "abcbcd", "abcd", "abcbcbcd"]
Expected: ["YES", "NO", "NO", "NO"]
```
