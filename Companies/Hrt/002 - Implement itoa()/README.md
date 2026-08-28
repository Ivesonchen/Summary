# Implement itoa()

| Field | Value |
| --- | --- |
| Company | Hrt |
| Difficulty | EASY |
| Topics | STRING |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/hrt/coding-questions/69c87a3021f6ab4226966de0/practice?questionId=69c87bbe21f6ab4226966de6 |

## Problem

*(This question is a variation of the LeetCode question [8. String to Integer (atoi)K](https://leetcode.com/problems/string-to-integer-atoi/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are implementing a utility function `itoa()` that converts an integer into its decimal string form with the requirements below:

- The input `value` is a 32-bit signed integer.
- Return the exact decimal representation of `value`.
- If `value` is negative, the returned string should start with `-`.
- If `value` is `0`, return `"0"`.
- You must do the conversion **manually** and **must not** use any built-in number-to-string helpers.

Implement `itoa()` function to return the decimal string representation of `value`.

**Constraints:**
- `$$-2^{31}$$` ≤ `value` ≤ `$$2^{31} - 1$$`

**Example 1:**
> **Input:** value = 12345
> **Output:** "12345"
> **Explanation:** The number 12345 already has decimal digits 1, 2, 3, 4, and 5 in order, so its string form is "12345".

**Example 2:**
> **Input:** value = -908
> **Output:** "-908"

**Example 3:**
> **Input:** value = 0
> **Output:** "0"

## Signature

```java
public String itoa(int value)
```

## Test cases

**Case 1**

```
Input:    value = 12345
Expected: "12345"
```

**Case 2**

```
Input:    value = -908
Expected: "-908"
```

**Case 3**

```
Input:    value = 0
Expected: "0"
```

**Case 4**

```
Input:    value = 7
Expected: "7"
```

**Case 5**

```
Input:    value = 1000
Expected: "1000"
```

**Case 6**

```
Input:    value = 2147483647
Expected: "2147483647"
```

**Case 7**

```
Input:    value = -2147483647
Expected: "-2147483647"
```
