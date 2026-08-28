# Evaluate String Expression II

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | MEDIUM |
| Topics | DEPTH_FIRST_SEARCH |
| Interview stage | SCREENING |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/678d3ddc8c349080cddc5f5d/practice?questionId=678d3e738c349080cddc5f5e |

## Problem

*(This question is a variation of the LeetCode question [224. Basic Calculator](https://leetcode.com/problems/basic-calculator/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

Given a string that represents a mathematical expression composed of spaces, numbers, and parentheses `"(
` and `")"`, and the operations `"add"` and `"mul"`. Evaluate the expression and compute the expression result.

The expression follows these rules:
- The input expression is always valid and consists only of numbers, `"("`, `")"`, `"add"`, `"mul"`, and space.
- An expression can be enclosed in parentheses and start with an operation (`"add"` or `"mul"`), followed by one or more sub-expressions separated by spaces.
- `"add"` denotes the addition of all subsequent sub-expressions.
- `"mul"` denotes multiplication of all subsequent sub-expressions.

**Constraints:**
- All numbers are non-negative integers;
- The operations are either `"add"` or `"mul"`.

**Example 1:**
> **Input:** expr = "( add 1 2 ( mul 3 4 5 ) 6 )"
**Output:** 69
**Explanation:** It computes 1 + 2 + (3 * 4 * 5) + 6 = 69

**Example 2:**
> **Input:** expr = "( mul ( add 1 2 ) ( mul 3 4 ) ( add 5 6 ) )"
**Output:** 396

**Example 3:**
> **Input:** expr = "( mul ( mul 2 3 ) ( add 1 ( mul 4 5 ) ) )"
**Output:** 126

## Signature

```java
public int evalStrExpression(String expr)
```

## Test cases

**Case 1**

```
Input:    expr = "( add 1 2 ( mul 3 4 5 ) 6 )"
Expected: 69
```

**Case 2**

```
Input:    expr = "( mul ( add 1 2 ) ( mul 3 4 ) ( add 5 6 ) )"
Expected: 396
```

**Case 3**

```
Input:    expr = "( mul ( mul 2 3 ) ( add 1 ( mul 4 5 ) ) )"
Expected: 126
```

**Case 4**

```
Input:    expr = "(add 1 1 1)"
Expected: 3
```

**Case 5**

```
Input:    expr = "( add ( add 1 ( mul 2 3 ) ) ( mul ( add 4 5 ) ( add 6 7 ) ) )"
Expected: 124
```
