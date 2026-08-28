# Basic Calculator

| Field | Value |
| --- | --- |
| Company | Snapchat |
| Difficulty | MEDIUM |
| Topics | STACK |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/snapchat/coding-questions/692cf0591abcca80b1122341/practice?questionId=692d0f861abcca80b112238f |

## Problem

*(This question is a variation of the LeetCode question [772. Basic Calculator III](https://leetcode.com/problems/basic-calculator-iii/description/). If you haven't completed that question yet, it is recommended to solve it first.)*  

You are implementing a calculator that evaluates a mathematical expression given as a string `s`.
The expression can contain **positive** and **negative** integers, the operators addition (`'+'`), subtraction (`'-'`), multiplication (`'*'`), division (`'/'`), as well as parentheses `'('` and `')'`.

The calculator must follow these requirements:
- **Division must truncate toward zero.** For example, `"5/2"` evaluates to 2, and `"-7/3"` evaluates to `-2`.
- **Negative numbers** may appear as operands and as results, such as in `"2*(-3)"`, `"-4/2"`, or `"-(3+2)"`.
- Parentheses can be used to change the standard precedence of operations.

Return the final integer result after evaluating `s`.

**Constraints:**

- 1 ≤ `s.length` ≤ 10<sup>5</sup>
- `s` consists of digits, operators `'+'`, `'-'`, `'*'`, `'/'`, parentheses `'('`, `')'`.
- The expression in `s` is always valid.
- You cannot use any built-in library functions that directly evaluate expressions.

**Example 1:**
> **Input:** s = "10+(-2)\*3"
> **Output:** 4
> **Explanation:** According to operator precedence, multiplication is performed before addition. First, evaluate the multiplication part: (-2) * 3 = -6. Then, add the result to the remaining number: 10 + (-6) = 4

**Example 2:**
> **Input:** s = "6/(-2)"
> **Output:** -3

**Example 3:**
> **Input:** s = "-2+8/2"
> **Output:** 2

## Signature

```java
public int calculate(String s)
```

## Test cases

**Case 1**

```
Input:    s = "10+(-2)*3"
Expected: 4
```

**Case 2**

```
Input:    s = "6/(-2)"
Expected: -3
```

**Case 3**

```
Input:    s = "-2+8/2"
Expected: 2
```

**Case 4**

```
Input:    s = "-10+3"
Expected: -7
```

**Case 5**

```
Input:    s = "2*(-5+5*2)/3+(6/2+(-8))"
Expected: -2
```

**Case 6**

```
Input:    s = "-(3+(-2-1)*4)"
Expected: 9
```

**Case 7**

```
Input:    s = "2*(-3)+4"
Expected: -2
```

**Case 8**

```
Input:    s = "(1+(4+5+2)-3)+(6+(-8))"
Expected: 7
```
