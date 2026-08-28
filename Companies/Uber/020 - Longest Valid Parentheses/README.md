# Longest Valid Parentheses

| Field | Value |
| --- | --- |
| Company | Uber |
| Difficulty | HARD |
| Topics | STACK |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/uber/coding-questions/6789bea411318cc872dd83ed/practice?questionId=6789c01711318cc872dd83ee |

## Problem

Given a string containing three types of brackets: curly brackets `{}`, square brackets `[]`, and parentheses `()`. The nesting rules are as follows:

- `{}` can contain `{}`, `[]` and `()`.
- `[]` can contain `[]` and `()`.
- `()` can only contain `()`.

Determine the length of the **longest** valid substring that adheres to these nesting rules.

**Constraints:**
- The input string consists only of the characters `{`, `}`, `[`, `]`, `(`, and `)`.
- The length of the input string is between 1 and 10<sup>5</sup>.

**Example 1:**
> **Input:** input = "[[[**{(())}**]"
**Output:** 6
**Explanation:** The longest valid substring is "{(())}", which has a length of 6.

**Example 2:**
> **Input:** input = "[[**{}\[\]**([{}])"
**Output:** 4

**Example 3:**
> **Input:** input = "))[[{{"
**Output:** 0

## Signature

```java
public int getMaxValidLength(String input)
```

## Test cases

**Case 1**

```
Input:    input = "[[[{(())}]"
Expected: 6
```

**Case 2**

```
Input:    input = "[[{}[]([{}])"
Expected: 4
```

**Case 3**

```
Input:    input = "))[[{{"
Expected: 0
```

**Case 4**

```
Input:    input = "[{}{()}))"
Expected: 6
```

**Case 5**

```
Input:    input = "()[]{}[][({]"
Expected: 8
```

**Case 6**

```
Input:    input = "({[]})"
Expected: 4
```

**Case 7**

```
Input:    input = "(()[])"
Expected: 4
```
