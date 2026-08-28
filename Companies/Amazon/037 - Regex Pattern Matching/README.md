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
