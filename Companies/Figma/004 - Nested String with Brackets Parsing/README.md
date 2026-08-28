# Nested String with Brackets Parsing

| Field | Value |
| --- | --- |
| Company | Figma |
| Difficulty | EASY |
| Topics | STACK |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/figma/coding-questions/69d1807617b72775cc49c007/practice?questionId=69d1807e17b72775cc49c008 |

## Problem

*This question is a variation of the LeetCode question [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

A text `s` string may contain parentheses, commas, and lowercase letters. A string is considered **well-formed** when:
- every opening parenthesis has a matching closing parenthesis,
- every closing parenthesis has a matching opening parenthesis,
- the parentheses are **properly nested**, 
- no prefix of the string contains more closing parentheses than opening parentheses.

Return `true` if the parentheses in `s` are well-formed, otherwise, return `false`.

**Constraints:**
- The length of `s` is between 1 and `$$10^4$$`.
- `s` contains only `'('`, `')'`, `','`, and lowercase English letters

**Example 1:**
> **Input:** s = "(a,b,c)"
> **Output:** true
> **Explanation:** The string contains one valid pair of parentheses, and the opening parenthesis is closed in the correct order.

**Example 2:**
> **Input:** s = "(a)"
> **Output:** true

**Example 3:**
> **Input:** s = "(((a)b)c)"
> **Output:** true

## Signature

```java
public boolean isWellFormed(String s)
```

## Test cases

**Case 1**

```
Input:    s = "(a,b,c)"
Expected: true
```

**Case 2**

```
Input:    s = "(a)"
Expected: true
```

**Case 3**

```
Input:    s = "(((a)b)c)"
Expected: true
```

**Case 4**

```
Input:    s = "(a)(b)(c)"
Expected: true
```

**Case 5**

```
Input:    s = "(a,b,c"
Expected: false
```

**Case 6**

```
Input:    s = ")(a)"
Expected: false
```

**Case 7**

```
Input:    s = "abc"
Expected: true
```

**Case 8**

```
Input:    s = "(a,())(b,c))"
Expected: false
```
